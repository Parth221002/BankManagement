package com.loan.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private Double income;
    // private double amount;
    private String role; // ADMIN or USER
    private String customerType; // Individual or Business
    private String govtId; // Government-issued ID  
    private String phoneNo; // Phone number
    private String address; // Address of the user

}
