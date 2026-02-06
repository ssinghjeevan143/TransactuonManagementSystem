package com.jeevan.tms.transaction_management_system.service;

import com.jeevan.tms.transaction_management_system.entity.Account;
import com.jeevan.tms.transaction_management_system.exception.ResourceNotFoundException;
import com.jeevan.tms.transaction_management_system.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    public Account createAccount(String name, double balance){
        if(balance < 0){
            throw new IllegalArgumentException("balance can't be negative");
        }
        Account account  = new Account();
        account.setAccountHolderName(name);
        account.setBalance(balance);
        account.setStatus("ACTIVE");
        return accountRepository.save(account);
    }


    public List<Account> getAllAccounts(){
        return accountRepository.findByStatus("ACTIVE");
    }

    public Account getAccountById(Long id){

        return accountRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Account not found"));
    }

    public List<Account> getDeletedAccount(){
        return accountRepository.findByStatus("DELETED");
    }

    public String deleteAccountById(Long id){
        Account account = accountRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Account not found"));
        account.setStatus("DELETED");
        accountRepository.save(account);
        return "Account deleted";
    }



}
