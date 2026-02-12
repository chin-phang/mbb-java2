package com.mbb.test.controller;

import com.mbb.test.dto.ApiErrorRes;
import com.mbb.test.dto.TransactionCriteria;
import com.mbb.test.dto.TransactionDto;
import com.mbb.test.exception.TransactionNotFoundException;
import com.mbb.test.service.TransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class TransactionController {
  
  private final TransactionService transactionService;

  @ExceptionHandler(TransactionNotFoundException.class)
  public ResponseEntity<ApiErrorRes> handleNotFoundException(TransactionNotFoundException ex) {
    ApiErrorRes apiErrRes = ApiErrorRes.builder()
        .errorCode(HttpStatus.NOT_FOUND)
        .errorMessage(ex.getMessage())
        .build();

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiErrRes);
  }

  @GetMapping("/transactions")
  public ResponseEntity<List<TransactionDto>> getAllTransactions(@ModelAttribute TransactionCriteria criteria, Pageable pageable) {
    log.info("getAllTransactions - criteria : {} | pageable : {}", criteria, pageable);

    Page<TransactionDto> result = transactionService.findAllByCriteria(criteria, pageable);

    HttpHeaders headers = new HttpHeaders();
    headers.add("X-Total-Count", String.valueOf(result.getTotalElements()));
    headers.add("X-Total-Pages", String.valueOf(result.getTotalPages()));

    log.info("getAllTransactions - result : {}", result);

    return ResponseEntity.ok().headers(headers).body(result.getContent());
  }

  @PutMapping("/transaction")
  public ResponseEntity<TransactionDto> updateTransaction(@RequestBody TransactionDto req) throws TransactionNotFoundException, IllegalAccessException {
    log.info("updateTransaction - request : {}", req);

    TransactionDto result = transactionService.update(req);

    log.info("updateTransaction - result : {}", result);
    return ResponseEntity.ok().body(result);
  }
}
