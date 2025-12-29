
package com.example.pismo.domain;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "document_number"))
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document_number", nullable = false)
    private String documentNumber;

    protected Account() {}
    public Account(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public Long getId() { return id; }
    public String getDocumentNumber() { return documentNumber; }
}
