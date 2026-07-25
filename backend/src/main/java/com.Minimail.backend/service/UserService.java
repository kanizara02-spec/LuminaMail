package com.Minimail.backend.service;

import com.Minimail.backend.entity.User;
import com.Minimail.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // =====================================================
    // REGISTER
    // =====================================================

    public User registerUser(User user) {

        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setActive(true);
        user.setEnabled(true);
        user.setDeleted(false);
        user.setOnline(false);
        user.setRole("USER");
        user.setEmailVerified(false);
        user.setVerificationToken(UUID.randomUUID().toString());
        user.setLoginCount(0);
        user.setFailedLoginAttempts(0);

        return userRepository.save(user);
    }

    // =====================================================
    // LOGIN SUCCESS
    // =====================================================

    public User loginUser(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();

        user.setLastLogin(LocalDateTime.now());
        user.setLastSeen(LocalDateTime.now());
        user.setOnline(true);
        user.setLoginCount(user.getLoginCount() + 1);
        user.setFailedLoginAttempts(0);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // LOGOUT
    // =====================================================

    public User logoutUser(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();

        user.setOnline(false);
        user.setLastLogout(LocalDateTime.now());
        user.setLastSeen(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // FAILED LOGIN
    // =====================================================

    public void increaseFailedLogin(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return;
        }

        User user = optionalUser.get();

        int attempts = user.getFailedLoginAttempts() + 1;

        user.setFailedLoginAttempts(attempts);

        if (attempts >= 5) {

            user.setAccountLocked(true);

            user.setLockTime(LocalDateTime.now());
        }

        userRepository.save(user);
    }

    // =====================================================
    // RESET FAILED LOGIN
    // =====================================================

    public void resetFailedLogin(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isPresent()) {

            User user = optionalUser.get();

            user.setFailedLoginAttempts(0);

            userRepository.save(user);
        }
    }

    // =====================================================
    // USER LIST
    // =====================================================

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getActiveUsers() {
        return userRepository.findByActiveTrue();
    }

    public List<User> getVerifiedUsers() {
        return userRepository.findByEmailVerifiedTrue();
    }

    public List<User> getLockedUsers() {
        return userRepository.findByAccountLockedTrue();
    }

    // =====================================================
    // PROFILE
    // =====================================================

    public User updateProfile(
            Integer id,
            String fullName,
            String profileImage
    ) {

        User user = getUserById(id);

        user.setFullName(fullName);
        user.setProfileImage(profileImage);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
    // =====================================================
    // PASSWORD
    // =====================================================

    public User updatePassword(
            Integer id,
            String password
    ) {

        User user = getUserById(id);

        user.setPassword(password);
        user.setLastPasswordChange(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // EMAIL VERIFICATION
    // =====================================================

    public User verifyEmail(String token) {

        Optional<User> optionalUser =
                userRepository.findByVerificationToken(token);

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("Invalid verification token");
        }

        User user = optionalUser.get();

        user.setEmailVerified(true);
        user.setVerificationToken(null);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // TWO FACTOR AUTHENTICATION
    // =====================================================

    public User enableTwoFactor(
            Integer id,
            String otpSecret
    ) {

        User user = getUserById(id);

        user.setTwoFactorEnabled(true);
        user.setOtpSecret(otpSecret);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User disableTwoFactor(Integer id) {

        User user = getUserById(id);

        user.setTwoFactorEnabled(false);
        user.setOtpSecret(null);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // RECOVERY EMAIL
    // =====================================================

    public User updateRecoveryEmail(
            Integer id,
            String recoveryEmail
    ) {

        User user = getUserById(id);

        user.setRecoveryEmail(recoveryEmail);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // ACCOUNT LOCK
    // =====================================================

    public User lockAccount(Integer id) {

        User user = getUserById(id);

        user.setAccountLocked(true);
        user.setLockTime(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User unlockAccount(Integer id) {

        User user = getUserById(id);

        user.setAccountLocked(false);
        user.setFailedLoginAttempts(0);
        user.setLockTime(null);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // TRUSTED DEVICE
    // =====================================================

    public User addTrustedDevice(
            Integer id,
            String deviceName,
            String ipAddress
    ) {

        User user = getUserById(id);

        user.setTrustedDevice(true);
        user.setLastDevice(deviceName);
        user.setLastIpAddress(ipAddress);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User removeTrustedDevice(Integer id) {

        User user = getUserById(id);

        user.setTrustedDevice(false);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // NOTIFICATIONS
    // =====================================================

    public User updateNotificationSettings(
            Integer id,
            boolean emailNotification,
            boolean securityNotification
    ) {

        User user = getUserById(id);

        user.setEmailNotification(emailNotification);
        user.setSecurityNotification(securityNotification);
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =====================================================
    // USER BY ID
    // =====================================================

    public User getUserById(Integer id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }
}