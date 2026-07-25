package com.Minimail.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "otp_verifications")
public class OtpVerification {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    private String email;



    private String otp;



    private boolean verified = false;



    private LocalDateTime createdAt;



    private LocalDateTime expiryTime;



    public OtpVerification() {

    }



    public Long getId() {

        return id;

    }



    public void setId(Long id) {

        this.id = id;

    }



    public String getEmail() {

        return email;

    }



    public void setEmail(String email) {

        this.email = email;

    }



    public String getOtp() {

        return otp;

    }



    public void setOtp(String otp) {

        this.otp = otp;

    }



    public boolean isVerified() {

        return verified;

    }



    public void setVerified(boolean verified) {

        this.verified = verified;

    }



    public LocalDateTime getCreatedAt() {

        return createdAt;

    }



    public void setCreatedAt(LocalDateTime createdAt) {

        this.createdAt = createdAt;

    }



    public LocalDateTime getExpiryTime() {

        return expiryTime;

    }



    public void setExpiryTime(LocalDateTime expiryTime) {

        this.expiryTime = expiryTime;

    }



    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

    }

}