package com.mbb.test.service;

import com.mbb.test.dto.TransactionCriteria;
import com.mbb.test.dto.TransactionDto;
import com.mbb.test.exception.TransactionNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    Page<TransactionDto> findAllByCriteria(TransactionCriteria criteria, Pageable pageable);
    TransactionDto update(TransactionDto req) throws TransactionNotFoundException, IllegalAccessException;
}
