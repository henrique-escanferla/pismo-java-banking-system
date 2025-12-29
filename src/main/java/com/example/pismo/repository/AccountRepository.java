
package com.example.pismo.repository;

import com.example.pismo.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByDocumentNumber(String documentNumber);
}
