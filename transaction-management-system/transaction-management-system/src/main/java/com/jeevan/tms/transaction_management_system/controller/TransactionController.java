package com.jeevan.tms.transaction_management_system.controller;

import com.jeevan.tms.transaction_management_system.dto.TransactionRequest;
import com.jeevan.tms.transaction_management_system.entity.Account;
import com.jeevan.tms.transaction_management_system.entity.Transaction;
import com.jeevan.tms.transaction_management_system.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin("*")
public class TransactionController {
    @Autowired
    private TransactionService service;

    public TransactionController(TransactionService transactionService) {
        this.service = transactionService;
    }

    @PostMapping
    public Transaction AddTransaction(@RequestBody TransactionRequest request){
        return service.processTransaction(request);
    }

    @PostMapping("/accounts/transfer")
    public String transferMoney(@RequestParam Long from, @RequestParam Long to, @RequestParam double amount) {
        return service.transferMoney(from, to, amount);
    }

    @GetMapping("/api/{accountId}")
    public List<Transaction> getTransactions(@PathVariable Long accountId){
        return service.getHistory(accountId);
    }

    @GetMapping("/alert/{accountId}")
    public String spendingAlert(@PathVariable Long accountId) {
        return service.spendingAlert(accountId);
    }

}
