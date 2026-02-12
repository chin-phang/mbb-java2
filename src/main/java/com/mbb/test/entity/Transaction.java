package com.mbb.test.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "mbb_transaction")
public class Transaction extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "trx_reference_no", length = 100, nullable = false, unique = true)
  private String trxRefNo;

  @Column(name = "account_no", length = 100, nullable = false)
  private String accountNo;

  @Column(name = "trx_amount", precision = 20, scale = 2, nullable = false)
  private BigDecimal trxAmount;

  @Column(name = "description", length = 200, nullable = false)
  private String description;

  @Column(name = "trx_date", nullable = false)
  private LocalDate trxDate;

  @Column(name = "trx_time", nullable = false)
  private LocalTime trxTime;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "customer_id", nullable = false)
  private Customer customer;
}
