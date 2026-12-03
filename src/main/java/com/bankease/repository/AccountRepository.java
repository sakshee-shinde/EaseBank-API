package com.bankease.repository;

import com.bankease.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository layer: Spring Data JPA gives us save, findById, findAll,
 * deleteById and more without writing any SQL.
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
}
