
package com.example.pismo.domain;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "key_value"))
public class IdempotencyKey {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "key_value", nullable = false)
    private String key;

    @Column(nullable = false)
    private String payloadHash;

    @OneToOne(optional = false)
    private Transaction transaction;

    protected IdempotencyKey() {}

    public IdempotencyKey(String key, String payloadHash, Transaction transaction) {
        this.key = key;
        this.payloadHash = payloadHash;
        this.transaction = transaction;
    }

    public String getPayloadHash() { return payloadHash; }
    public Transaction getTransaction() { return transaction; }
}
