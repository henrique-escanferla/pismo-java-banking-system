
package com.example.pismo.service;

import com.example.pismo.domain.*;
import com.example.pismo.repository.*;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final OperationTypeRepository operationTypeRepository;
    private final TransactionRepository transactionRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;
    private final TransactionAmountPolicy amountPolicy;

    @Value("${transactions.idempotency.enabled:true}")
    private boolean idempotencyEnabled;

    public TransactionService(AccountRepository accountRepository,
                              OperationTypeRepository operationTypeRepository,
                              TransactionRepository transactionRepository,
                              IdempotencyKeyRepository idempotencyKeyRepository,
                              TransactionAmountPolicy amountPolicy) {
        this.accountRepository = accountRepository;
        this.operationTypeRepository = operationTypeRepository;
        this.transactionRepository = transactionRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
        this.amountPolicy = amountPolicy;
    }

    @Transactional
    public Transaction create(String key, Long accountId, Long operationTypeId, BigDecimal amount) {

        String payloadHash = DigestUtils.sha256Hex(accountId + "|" + operationTypeId + "|" + amount);

        if (idempotencyEnabled) {
            var existing = idempotencyKeyRepository.findByKey(key);
            if (existing.isPresent()) {
                if (!existing.get().getPayloadHash().equals(payloadHash)) {
                    throw new IllegalStateException("Idempotency key reused with different payload");
                }
                return existing.get().getTransaction();
            }
        }

        Account account = accountRepository.findById(accountId).orElseThrow();
        OperationType op = operationTypeRepository.findById(operationTypeId).orElseThrow();

        BigDecimal normalized = amountPolicy.normalize(amount, op);
        Transaction tx = transactionRepository.save(new Transaction(account, op, normalized));

        idempotencyKeyRepository.save(new IdempotencyKey(key, payloadHash, tx));
        return tx;
    }
}
