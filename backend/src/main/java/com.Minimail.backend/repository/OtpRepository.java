package com.Minimail.backend.repository;

import com.Minimail.backend.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface OtpRepository extends JpaRepository<OtpVerification, Long> {


    Optional<OtpVerification> findByEmailAndOtp(
            String email,
            String otp
    );


    Optional<OtpVerification> findTopByEmailOrderByCreatedAtDesc(
            String email
    );


    void deleteByEmail(
            String email
    );


}