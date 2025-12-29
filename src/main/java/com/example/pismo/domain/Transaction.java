
package com.example.pismo.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Account account;

    @ManyToOne(optional = false)
    private OperationType operationType;

    private BigDecimal amount;
    private LocalDateTime eventDate;

    protected Transaction() {}

    public Transaction(Account account, OperationType operationType, BigDecimal amount) {
        this.account = account;
        this.operationType = operationType;
        this.amount = amount;
        this.eventDate = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Account getAccount() { return account; }
    public OperationType getOperationType() { return operationType; }
    public BigDecimal getAmount() { return amount; }
}
