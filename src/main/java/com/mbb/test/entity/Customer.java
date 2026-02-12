package com.mbb.test.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "customer")
public class Customer extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @Column(name = "email", length = 100, nullable = false, unique = true)
  private String email;

  @Column(name = "mobile_no", length = 20, nullable = false)
  private String mobileNo;

  @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<Account> accounts = new LinkedHashSet<>();

  @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<Transaction> transactions = new LinkedHashSet<>();

  public void addAccount(Account account) {
    accounts.add(account);
    account.setCustomer(this);
  }

  public void removeAccount(Account account) {
    accounts.remove(account);
    account.setCustomer(null);
  }

  public void addTransaction(Transaction transaction) {
    transactions.add(transaction);
    transaction.setCustomer(this);
  }

  public void removeTransaction(Transaction transaction) {
    transactions.remove(transaction);
    transaction.setCustomer(null);
  }
}
