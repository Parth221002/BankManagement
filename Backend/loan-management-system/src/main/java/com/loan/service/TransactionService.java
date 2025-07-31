package com.loan.service;

import com.loan.model.Transaction;
import com.loan.model.Account;
import com.loan.model.User;
import com.loan.repository.TransactionRepository;
import com.loan.repository.AccountRepository;
import com.loan.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    // Save a new transaction
    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Get transaction by ID
    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }

    // Get transactions by transaction ID
    public List<Transaction> getTransactionsByTransactionId(Long transactionId) {
        return transactionRepository.findByTransactionId(transactionId);
    }

    // Get transactions by transaction type
    public List<Transaction> getTransactionsByType(String transactionType) {
        return transactionRepository.findByTransactionType(transactionType);
    }

    // Get transactions by from account
    public List<Transaction> getTransactionsByFromAccount(Account fromAccount) {
        return transactionRepository.findByFromAccount(fromAccount);
    }

    // Get transactions by to account
    public List<Transaction> getTransactionsByToAccount(Account toAccount) {
        return transactionRepository.findByToAccount(toAccount);
    }

    // Get transactions by from account ID
    public List<Transaction> getTransactionsByFromAccountId(Long fromAccountId) {
        return transactionRepository.findByFromAccount_Id(fromAccountId);
    }

    // Get transactions by to account ID
    public List<Transaction> getTransactionsByToAccountId(Long toAccountId) {
        return transactionRepository.findByToAccount_Id(toAccountId);
    }

    // Get transactions between date range
    public List<Transaction> getTransactionsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return transactionRepository.findByTransactionDateBetween(startDate, endDate);
    }

    // Get transactions by user ID
    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepository.findByUser_Id(userId);
    }

    // Get transactions by user ID and transaction type
    public List<Transaction> getTransactionsByUserIdAndType(Long userId, String transactionType) {
        return transactionRepository.findByUser_IdAndTransactionType(userId, transactionType);
    }

    // Get transaction history for a user (ordered by date descending)
    public List<Transaction> getTransactionHistory(Long userId) {
        return transactionRepository.findByUser_IdOrderByTransactionDateDesc(userId);
    }

    // Get transactions involving a specific account (either from or to)
    public List<Transaction> getTransactionsInvolvingAccount(Long accountId) {
        return transactionRepository.findByFromAccount_IdOrToAccount_Id(accountId, accountId);
    }


    public Transaction processWithdrawal(String pin, Double amount, String description) {
    // Find the account by pin
    Account fromAccount = accountRepository.findByPin(pin)
        .orElseThrow(() -> new RuntimeException("Account not found for provided PIN"));

    User user = fromAccount.getUser();
    if (user == null) {
        throw new RuntimeException("No user associated with this account");
    }

    if (amount == null || amount <= 0) {
        throw new RuntimeException("Amount must be greater than 0");
    }

    // Check sufficient balance
    if (fromAccount.getBalance() < amount) {
        throw new RuntimeException("Insufficient balance");
    }

    // Create transaction
    Transaction transaction = new Transaction();
    transaction.setTransactionType("WITHDRAW");
    transaction.setAmount(amount);
    transaction.setUser(user);
    transaction.setFromAccount(fromAccount);
    transaction.setToAccount(null); // Not needed for withdraw
    transaction.setTransactionDate(java.time.LocalDateTime.now());

    // Update account balance
    fromAccount.setBalance(fromAccount.getBalance() - amount);
    accountRepository.save(fromAccount);

    // Save transaction
    return transactionRepository.save(transaction);
}
   
    

    // Delete transaction by ID
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    // Check if transaction exists
    public boolean existsById(Long id) {
        return transactionRepository.existsById(id);
    }

    // Get total transaction amount by user and type
    public Double getTotalAmountByUserAndType(Long userId, String transactionType) {
        List<Transaction> transactions = getTransactionsByUserIdAndType(userId, transactionType);
        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // // Get recent transactions (last 30 days) for a user
    public List<Transaction> getRecentTransactions(Long userId, int days) {
        LocalDateTime endDate = LocalDateTime.now();
        LocalDateTime startDate = endDate.minusDays(days);
        return transactionRepository.findByUser_IdAndTransactionDateBetween(userId, startDate, endDate);
    }

    // ...existing code...

public Transaction processDeposit(Long toAccountId, Double amount, String description) {
    // Find the account
    Account toAccount = accountRepository.findById(toAccountId)
        .orElseThrow(() -> new RuntimeException("Account not found"));

    User user = toAccount.getUser();
    if (user == null) {
        throw new RuntimeException("No user associated with this account");
    }

    if (amount == null || amount <= 0) {
        throw new RuntimeException("Amount must be greater than 0");
    }

    // Create transaction
    Transaction transaction = new Transaction();
    transaction.setTransactionType("DEPOSIT");
    transaction.setAmount(amount);
    transaction.setUser(user);
    transaction.setToAccount(toAccount);
    transaction.setTransactionDate(java.time.LocalDateTime.now());
    transaction.setFromAccount(null); // Not needed for deposit

    // Update account balance
    toAccount.setBalance(toAccount.getBalance() + amount);
    accountRepository.save(toAccount);

    // Save transaction
    return transactionRepository.save(transaction);
}


public Transaction processTransfer(String recipientAccountNumber, String pin, Double amount, String description) {
    // Find sender account by PIN
    Account fromAccount = accountRepository.findByPin(pin)
        .orElseThrow(() -> new RuntimeException("Sender account not found for provided PIN"));

    // Find recipient account by account number
    Account toAccount = accountRepository.findById(Long.parseLong(recipientAccountNumber))
        .orElseThrow(() -> new RuntimeException("Recipient account not found"));

    User user = fromAccount.getUser();
    if (user == null) {
        throw new RuntimeException("No user associated with sender account");
    }

    if (amount == null || amount <= 0) {
        throw new RuntimeException("Amount must be greater than 0");
    }

    // Check sufficient balance
    if (fromAccount.getBalance() < amount) {
        throw new RuntimeException("Insufficient balance");
    }

    // Create transaction
    Transaction transaction = new Transaction();
    transaction.setTransactionType("TRANSFER");
    transaction.setAmount(amount);
    transaction.setUser(user);
    transaction.setFromAccount(fromAccount);
    transaction.setToAccount(toAccount);
    transaction.setDescription(description);
    transaction.setTransactionDate(java.time.LocalDateTime.now());

    // Update both account balances
    fromAccount.setBalance(fromAccount.getBalance() - amount);
    toAccount.setBalance(toAccount.getBalance() + amount);

    accountRepository.save(fromAccount);
    accountRepository.save(toAccount);

    // Save transaction
    return transactionRepository.save(transaction);
}
}