package com.loan.model;

import jakarta.persistence.*;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private Double loanAmount;
    private String purpose;
    private int creditScore;

    private String status = "PENDING";

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "document_path")
    private String documentPath;

    public LoanApplication() {}

    public LoanApplication(Long id, String fullName, String email, Double loanAmount,
                           String purpose, int creditScore, String status, User user,
                           String documentPath) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.loanAmount = loanAmount;
        this.purpose = purpose;
        this.creditScore = creditScore;
        this.status = status;
        this.user = user;
        this.documentPath = documentPath;
    }

    @PrePersist
    public void prePersist() {
        if (this.creditScore == 0) {
            this.creditScore = (int)(Math.random() * (850 - 701 + 1)) + 701;
        }
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }
}
