package com.abc.mm.repository;

import com.abc.mm.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {

    Optional<Account> findBAccountByUsernameOrEmail(String username, String email);
    boolean existsAccountByEmail(String email);
}
