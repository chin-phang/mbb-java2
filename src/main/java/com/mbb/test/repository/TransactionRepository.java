package com.mbb.test.repository;

import com.mbb.test.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {

  @Query("SELECT t FROM Transaction t WHERE t.trxRefNo = ?1")
  Optional<Transaction> findByTrxRefNo(String trxRefNo);
}
