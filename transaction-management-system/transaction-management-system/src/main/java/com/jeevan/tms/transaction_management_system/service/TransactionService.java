package com.jeevan.tms.transaction_management_system.service;

import com.jeevan.tms.transaction_management_system.dto.TransactionRequest;
import com.jeevan.tms.transaction_management_system.entity.Account;
import com.jeevan.tms.transaction_management_system.entity.Transaction;
import com.jeevan.tms.transaction_management_system.exception.InsufficientBalanceException;
import com.jeevan.tms.transaction_management_system.exception.ResourceNotFoundException;
import com.jeevan.tms.transaction_management_system.repository.AccountRepository;
import com.jeevan.tms.transaction_management_system.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public Transaction processTransaction(TransactionRequest request) {
        if(request.getAmount() <= 0){
            throw new InsufficientBalanceException("Balance must be greater than 0");
        }

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(()->new ResourceNotFoundException("Account not found"));

        if(!account.getStatus().equals("ACTIVE")){
            throw new IllegalStateException("Account is not ACTIVE");
        }
        if(!request.getType().equalsIgnoreCase("DEBIT") &&
                !request.getType().equalsIgnoreCase("CREDIT")){
            throw new IllegalArgumentException("Transaction type must be DEBIT or CREDIT");
        }
        accountRepository.save(account);

        Transaction tx = new Transaction();
        tx.setAmount(request.getAmount());
        tx.setType(request.getType().toUpperCase());
        tx.setTimestamp(LocalDateTime.now());
        tx.setAccount(account);

        return transactionRepository.save(tx);

    }
    @Transactional
    public String transferMoney(Long fromAccountId, Long toAccountId, double amount) {
        Account sender = accountRepository.findById(fromAccountId)
                .orElseThrow(()->new ResourceNotFoundException("Account not found"));

        Account reciever = accountRepository.findById(toAccountId)
                .orElseThrow(()->new ResourceNotFoundException("Account not found"));

        if(sender.getBalance()<amount){
            throw new InsufficientBalanceException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance()-amount);
        reciever.setBalance(reciever.getBalance()+amount);

        accountRepository.save(sender);
        accountRepository.save(reciever);

        Transaction debitTx = new Transaction();
        debitTx.setAccount(sender);
        debitTx.setAmount(amount);
        debitTx.setType("DEBIT");
        debitTx.setTimestamp(LocalDateTime.now());
        transactionRepository.save(debitTx);


        Transaction creditTx = new Transaction();
        creditTx.setAccount(reciever);
        creditTx.setAmount(amount);
        creditTx.setType("CREDIT");
        creditTx.setTimestamp(LocalDateTime.now());
        transactionRepository.save(creditTx);

        return "Tranfer Successfully";
    }


    public List<Transaction> getHistory(Long accountId){
        return transactionRepository.findByAccountAccountId(accountId);
    }

    public String spendingAlert(Long accountId){
        List<Transaction> list = getHistory(accountId);

        double totalDebit = list.stream()
                .filter(t -> t.getType().equals("DEBIT"))
                .mapToDouble(Transaction :: getAmount)
                .sum();

        if(totalDebit >  5000) {
            return "Transaction has been spending for more than 5000";
        }
        return "Spending is normal";
    }

}
