package com.jeevan.tms.transaction_management_system.repository;

import com.jeevan.tms.transaction_management_system.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction> findByAccountAccountId(Long accountId);
    void deleteByAccount_AccountId(Long accountId);

}
