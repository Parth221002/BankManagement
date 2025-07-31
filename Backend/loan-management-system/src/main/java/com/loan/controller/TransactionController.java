package com.loan.controller;

import com.loan.model.Transaction;
import com.loan.model.Account;
import com.loan.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Create a new transaction
    @PostMapping("/create")
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {
        try {
            Transaction savedTransaction = transactionService.saveTransaction(transaction);
            return ResponseEntity.ok(savedTransaction);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Get all transactions
    @GetMapping("/all")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    // Get transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        Optional<Transaction> transaction = transactionService.getTransactionById(id);
        return transaction.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    // Get transactions by transaction ID
    @GetMapping("/transaction-id/{transactionId}")
    public ResponseEntity<List<Transaction>> getTransactionsByTransactionId(@PathVariable Long transactionId) {
        List<Transaction> transactions = transactionService.getTransactionsByTransactionId(transactionId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions by type
    @GetMapping("/type/{transactionType}")
    public ResponseEntity<List<Transaction>> getTransactionsByType(@PathVariable String transactionType) {
        List<Transaction> transactions = transactionService.getTransactionsByType(transactionType);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions by from account ID
    @GetMapping("/from-account/{fromAccountId}")
    public ResponseEntity<List<Transaction>> getTransactionsByFromAccountId(@PathVariable Long fromAccountId) {
        List<Transaction> transactions = transactionService.getTransactionsByFromAccountId(fromAccountId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions by to account ID
    @GetMapping("/to-account/{toAccountId}")
    public ResponseEntity<List<Transaction>> getTransactionsByToAccountId(@PathVariable Long toAccountId) {
        List<Transaction> transactions = transactionService.getTransactionsByToAccountId(toAccountId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Transaction>> getTransactionsByUserId(@PathVariable Long userId) {
        List<Transaction> transactions = transactionService.getTransactionsByUserId(userId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions by user ID and type
    @GetMapping("/user/{userId}/type/{transactionType}")
    public ResponseEntity<List<Transaction>> getTransactionsByUserIdAndType(
            @PathVariable Long userId, @PathVariable String transactionType) {
        List<Transaction> transactions = transactionService.getTransactionsByUserIdAndType(userId, transactionType);
        return ResponseEntity.ok(transactions);
    }

    // Get transaction history for a user
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@PathVariable Long userId) {
        List<Transaction> transactions = transactionService.getTransactionHistory(userId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions involving a specific account
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactionsInvolvingAccount(@PathVariable Long accountId) {
        List<Transaction> transactions = transactionService.getTransactionsInvolvingAccount(accountId);
        return ResponseEntity.ok(transactions);
    }

    // Get transactions between date range
    @GetMapping("/date-range")
    public ResponseEntity<List<Transaction>> getTransactionsByDateRange(
            @RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDateTime start = LocalDateTime.parse(startDate);
            LocalDateTime end = LocalDateTime.parse(endDate);
            List<Transaction> transactions = transactionService.getTransactionsByDateRange(start, end);
            return ResponseEntity.ok(transactions);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        try {
            transactionService.deleteTransaction(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Check if transaction exists
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> existsById(@PathVariable Long id) {
        boolean exists = transactionService.existsById(id);
        return ResponseEntity.ok(exists);
    }

    // Get total amount by user and type
    @GetMapping("/total/{userId}/type/{transactionType}")
    public ResponseEntity<Double> getTotalAmountByUserAndType(
            @PathVariable Long userId, @PathVariable String transactionType) {
        Double total = transactionService.getTotalAmountByUserAndType(userId, transactionType);
        return ResponseEntity.ok(total);
    }

    // Get recent transactions
    @GetMapping("/recent/{userId}")
    public ResponseEntity<List<Transaction>> getRecentTransactions(
            @PathVariable Long userId, @RequestParam(defaultValue = "30") int days) {
        List<Transaction> transactions = transactionService.getRecentTransactions(userId, days);
        return ResponseEntity.ok(transactions);
    }

    // ...existing code...

    // Deposit money into an account
    @PostMapping("/deposit")
    public ResponseEntity<Transaction> processDeposit(@RequestBody DepositRequest request) {
        try {
            Transaction transaction = transactionService.processDeposit(
                request.getToAccountId(),
                request.getAmount(),
                request.getDescription()
            );
            return ResponseEntity.ok(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .header("Error-Message", e.getMessage())
                                 .build();
        }
    }

    // DTO for deposit request
     public static class DepositRequest {
        private Long toAccountId;
        private Double amount;
        private String description;

        public DepositRequest() {}

        public DepositRequest(Long toAccountId, Double amount, String description) {
            this.toAccountId = toAccountId;
            this.amount = amount;
            this.description = description;
        }

        public Long getToAccountId() { return toAccountId; }
        public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }
    
    // ...existing code...

   // Withdraw money from an account
    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> processWithdrawal(@RequestBody WithdrawalRequest request) {
        try {
            Transaction transaction = transactionService.processWithdrawal(
                request.getPin(),
                request.getAmount(),
                request.getDescription()
            );
            return ResponseEntity.ok(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .header("Error-Message", e.getMessage())
                                 .build();
        }
    }

    // DTO for withdrawal request
    public static class WithdrawalRequest {
        private String pin;
        private Double amount;
        private String description;

        public WithdrawalRequest() {}

        public WithdrawalRequest(String pin, Double amount, String description) {
            this.pin = pin;
            this.amount = amount;
            this.description = description;
        }

        public String getPin() { return pin; }
        public void setPin(String pin) { this.pin = pin; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }


    // ...existing code...

    // Transfer money between accounts
    @PostMapping("/transfer")
    public ResponseEntity<Transaction> processTransfer(@RequestBody TransferRequest request) {
        try {
            Transaction transaction = transactionService.processTransfer(
                request.getRecipientAccountNumber(),
                request.getPin(),
                request.getAmount(),
                request.getDescription()
            );
            return ResponseEntity.ok(transaction);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .header("Error-Message", e.getMessage())
                                 .build();
        }
    }

    // DTO for transfer request
    public static class TransferRequest {
        private String recipientAccountNumber;
        private String pin;
        private Double amount;
        private String description;

        public TransferRequest() {}

        public TransferRequest(String recipientAccountNumber, String pin, Double amount, String description) {
            this.recipientAccountNumber = recipientAccountNumber;
            this.pin = pin;
            this.amount = amount;
            this.description = description;
        }

        public String getRecipientAccountNumber() { return recipientAccountNumber; }
        public void setRecipientAccountNumber(String recipientAccountNumber) { this.recipientAccountNumber = recipientAccountNumber; }

        public String getPin() { return pin; }
        public void setPin(String pin) { this.pin = pin; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

// ...existing code...
// ...existing code...

}