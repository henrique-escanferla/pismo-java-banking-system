
package com.example.pismo.domain;

import jakarta.persistence.*;

@Entity
public class OperationType {
    @Id
    private Long id;
    private String description;
    private boolean credit;

    protected OperationType() {}
    public OperationType(Long id, String description, boolean credit) {
        this.id = id;
        this.description = description;
        this.credit = credit;
    }

    public Long getId() { return id; }
    public boolean isCredit() { return credit; }
}
