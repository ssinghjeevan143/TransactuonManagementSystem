package com.jeevan.tms.transaction_management_system.repository;

import com.jeevan.tms.transaction_management_system.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByStatus(String status);
    long countByStatus(String status);
}
