
package com.example.pismo.service;

import com.example.pismo.domain.OperationType;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class TransactionAmountPolicy {
    public BigDecimal normalize(BigDecimal amount, OperationType operationType) {
        BigDecimal abs = amount.abs();
        return operationType.isCredit() ? abs : abs.negate();
    }
}
