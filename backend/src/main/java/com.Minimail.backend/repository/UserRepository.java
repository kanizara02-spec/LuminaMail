package com.Minimail.backend.repository;

import com.Minimail.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByActiveTrue();

    List<User> findByAccountLockedTrue();

    List<User> findByEmailVerifiedTrue();

    List<User> findByEnabledTrue();

    List<User> findByDeletedFalse();

    List<User> findByRole(String role);

    List<User> findByTwoFactorEnabledTrue();

    User findByOtpSecret(String otpSecret);

    User findByVerificationToken(String verificationToken);

    User findByRecoveryEmail(String recoveryEmail);

    List<User> findByTrustedDeviceTrue();

    List<User> findByLastLoginIsNotNull();

    List<User> findByFailedLoginAttemptsGreaterThan(Integer attempts);
}