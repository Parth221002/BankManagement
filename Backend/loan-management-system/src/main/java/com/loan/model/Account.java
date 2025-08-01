package com.loan.model;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Account {

    @Id
    @Column(name = "accountid")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String accountType;
    private double balance;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @Column(nullable = false, length = 6)
    private String pin; // 4–6 digit PIN stored as String

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Method to validate PIN
    public boolean validatePin(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin);
    }

    // Method to set PIN with validation
    public void setPin(String pin) {
        if (pin != null && pin.matches("\\d{4,6}")) {
            this.pin = pin;
        } else {
            throw new IllegalArgumentException("PIN must be a 4 to 6 digit number.");
        }
    }

    // Method to change PIN (requires old PIN verification)
    public boolean changePin(String oldPin, String newPin) {
        if (validatePin(oldPin)) {
            setPin(newPin);
            return true;
        }
        return false;
    }

    // Hide PIN in toString for security
    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", accountType='" + accountType + '\'' +
                ", balance=" + balance +
                ", startDate=" + startDate +
                ", pin=****" +
                ", user=" + (user != null ? user.getId() : null) +
                '}';
    }

    // Getters and Setters

    public long getAccountID() {
        return id;
    }

    public void setAccountID(long id) {
        this.id = id;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getPin() {
        return pin;
    }

    // setPin(String) is already defined above with validation
}
