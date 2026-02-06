package com.jeevan.tms.transaction_management_system.controller;

import com.jeevan.tms.transaction_management_system.entity.Account;
import com.jeevan.tms.transaction_management_system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service){
        this.service = service;
    }
    @PostMapping
    public Account create(@RequestParam String name, @RequestParam double balance) {
        return service.createAccount(name,balance);
    }

    @GetMapping
    public List<Account> allAccounts(){
        return service.getAllAccounts();
    }

    @GetMapping("/deleted")
    public List<Account> deletedAccounts(){
        return service.getDeletedAccount();
    }

    @DeleteMapping("{id}")
    public String deleteAccount(@PathVariable Long id){
        return service.deleteAccountById(id);
    }
}