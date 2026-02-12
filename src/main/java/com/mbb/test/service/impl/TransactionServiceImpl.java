package com.mbb.test.service.impl;

import com.mbb.test.config.ApplicationProperties;
import com.mbb.test.dto.IpAddExtApiRes;
import com.mbb.test.dto.TransactionCriteria;
import com.mbb.test.dto.TransactionDto;
import com.mbb.test.entity.Transaction;
import com.mbb.test.exception.TransactionNotFoundException;
import com.mbb.test.repository.TransactionRepository;
import com.mbb.test.service.TransactionService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    private final ApplicationProperties applicationProperties;

    private final RestClient dummyJsonRestClient;

    @Override
    public Page<TransactionDto> findAllByCriteria(TransactionCriteria criteria, Pageable pageable) {
        Specification<Transaction> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getAccountNo() != null && !criteria.getAccountNo().isEmpty()) {
                predicates.add(root.get("accountNo").in(criteria.getAccountNo()));
            }
            if (criteria.getDescription() != null) {
                predicates.add(cb.like(cb.lower(root.get("description")), "%" + criteria.getDescription().toLowerCase() + "%"));
            }
            if (criteria.getCustomerId() != null) {
                predicates.add(cb.equal(root.get("customer").get("id"), criteria.getCustomerId()));
            }
            if (criteria.getMinAmount() != null && criteria.getMaxAmount() != null) {
                predicates.add(cb.between(root.get("trxAmount"), criteria.getMinAmount(), criteria.getMaxAmount()));
            } else {
                if (criteria.getMinAmount() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("trxAmount"), criteria.getMinAmount()));
                }
                if (criteria.getMaxAmount() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("trxAmount"), criteria.getMaxAmount()));
                }
            }
            if (criteria.getStartDate() != null && criteria.getEndDate() != null) {
                predicates.add(cb.between(root.get("trxDate"), criteria.getStartDate(), criteria.getEndDate()));
            } else {
                if (criteria.getStartDate() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("trxDate"), criteria.getStartDate()));
                }
                if (criteria.getEndDate() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("trxDate"), criteria.getEndDate()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return transactionRepository.findAll(spec, pageable).map(this::mapToDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TransactionDto update(TransactionDto req) throws TransactionNotFoundException, IllegalAccessException {

        IpAddExtApiRes ipAddExtApiRes = dummyJsonRestClient.get()
            .retrieve()
            .body(IpAddExtApiRes.class);

      if (ipAddExtApiRes.getIp() == null || ipAddExtApiRes.getUserAgent() == null) {
            throw new IllegalAccessException();
        }

        Transaction transaction = transactionRepository.findByTrxRefNo(req.getTrxRefNo())
                .orElseThrow(() -> new TransactionNotFoundException("Transaction not found"));

        if (req.getDescription() != null) {
            transaction.setDescription(req.getDescription());
        }
        
        return mapToDto(transactionRepository.save(transaction));
    }

    private TransactionDto mapToDto(Transaction transaction) {
        TransactionDto dto = new TransactionDto();
        dto.setTrxRefNo(transaction.getTrxRefNo());
        dto.setAccountNo(transaction.getAccountNo());
        dto.setTrxAmount(transaction.getTrxAmount());
        dto.setDescription(transaction.getDescription());
        dto.setTrxDate(transaction.getTrxDate());
        dto.setTrxTime(transaction.getTrxTime());
        dto.setCustomerId(transaction.getCustomer().getId());
        return dto;
    }
}
