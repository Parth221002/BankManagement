package com.loan.repository;

import com.loan.model.Transaction;
import com.loan.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    // Find transactions by transaction ID
    List<Transaction> findByTransactionId(Long transactionId);

    // Find transactions by transaction type
    List<Transaction> findByTransactionType(String transactionType);
    
    // Find transactions by from account
    List<Transaction> findByFromAccount(Account fromAccount);
    
    // Find transactions by to account
    List<Transaction> findByToAccount(Account toAccount);
    
    // Find transactions by from account ID
    List<Transaction> findByFromAccount_Id(Long fromAccountId);
    
    // Find transactions by to account ID  
    List<Transaction> findByToAccount_Id(Long toAccountId);
    
    // Find transactions between date range
    List<Transaction> findByTransactionDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find transactions by user ID and transaction type
    List<Transaction> findByUser_IdAndTransactionType(Long userId, String transactionType);
    
    // Find transactions by user ID ordered by date descending
    List<Transaction> findByUser_IdOrderByTransactionDateDesc(Long userId);
    
    // Find transactions by user ID
    List<Transaction> findByUser_Id(Long userId);
    
    // Find transactions involving a specific account
    List<Transaction> findByFromAccount_IdOrToAccount_Id(Long fromAccountId, Long toAccountId);

    List<Transaction> findByUser_IdAndTransactionDateBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);
}