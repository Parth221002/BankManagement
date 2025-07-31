package com.loan.model;

import java.time.LocalDate;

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
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment
    private long id;

    private String accountType;
    private double balance;
    private LocalDate startDate;

    @Column(nullable = false, length = 6)
    private String pin; // 4-6 digit PIN for account security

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
            throw new IllegalArgumentException("PIN must be 4-6 digits");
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
                ", pin=****" + // Hide actual PIN
                ", user=" + (user != null ? user.getId() : null) +
                '}';
    }

}