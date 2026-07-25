package com.Minimail.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    // =====================================================
    // PRIMARY KEY
    // =====================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // =====================================================
    // BASIC INFORMATION
    // =====================================================

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String profileImage;

    private boolean active = true;

    // =====================================================
    // ROLE MANAGEMENT
    // =====================================================

    @Column(nullable = false)
    private String role = "USER";

    // =====================================================
    // ACCOUNT STATUS
    // =====================================================

    private boolean accountLocked = false;

    private LocalDateTime lockTime;

    private boolean emailVerified = false;

    private String verificationToken;

    private boolean accountExpired = false;

    private boolean credentialsExpired = false;

    private boolean enabled = true;

    // =====================================================
    // PASSWORD SECURITY
    // =====================================================

    private String passwordStrength;

    private LocalDateTime lastPasswordChange;

    private Integer failedLoginAttempts = 0;

    // =====================================================
    // TWO FACTOR AUTHENTICATION
    // =====================================================

    private boolean twoFactorEnabled = false;

    private String otpSecret;

    private String recoveryEmail;

    // =====================================================
    // DEVICE SECURITY
    // =====================================================

    private boolean trustedDevice = false;

    private String lastDevice;

    private String lastIpAddress;

    // =====================================================
    // LOGIN DETAILS
    // =====================================================

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime lastLogin;

    private LocalDateTime lastLogout;

    private LocalDateTime lastSeen;

    private Integer loginCount = 0;

    // =====================================================
    // USER SETTINGS
    // =====================================================

    private String language = "en";

    private String timezone = "Asia/Kolkata";

    private String theme = "LIGHT";

    private boolean emailNotification = true;

    private boolean securityNotification = true;

    private boolean marketingNotification = false;

    // =====================================================
    // MAIL SETTINGS
    // =====================================================

    private boolean spamFilterEnabled = true;

    private boolean aiAssistantEnabled = true;

    private boolean autoReplyEnabled = false;

    private boolean emailEncryptionEnabled = false;

    // =====================================================
    // PROFILE STATUS
    // =====================================================

    private boolean online = false;

    private String status = "AVAILABLE";

    // =====================================================
    // AUDIT
    // =====================================================

    private boolean deleted = false;

    private String createdBy = "SYSTEM";

    private String updatedBy = "SYSTEM";

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public User() {
    }

    @PrePersist
    public void prePersist() {

        LocalDateTime now = LocalDateTime.now();

        this.createdAt = now;

        this.updatedAt = now;

        this.lastSeen = now;

        if (this.loginCount == null) {
            this.loginCount = 0;
        }

        if (this.failedLoginAttempts == null) {
            this.failedLoginAttempts = 0;
        }

        if (this.language == null) {
            this.language = "en";
        }

        if (this.theme == null) {
            this.theme = "LIGHT";
        }

        if (this.timezone == null) {
            this.timezone = "Asia/Kolkata";
        }

    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isAccountLocked() {
        return accountLocked;
    }

    public void setAccountLocked(boolean accountLocked) {
        this.accountLocked = accountLocked;
    }

    public LocalDateTime getLockTime() {
        return lockTime;
    }

    public void setLockTime(LocalDateTime lockTime) {
        this.lockTime = lockTime;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public String getVerificationToken() {
        return verificationToken;
    }

    public void setVerificationToken(String verificationToken) {
        this.verificationToken = verificationToken;
    }

    public boolean isAccountExpired() {
        return accountExpired;
    }

    public void setAccountExpired(boolean accountExpired) {
        this.accountExpired = accountExpired;
    }

    public boolean isCredentialsExpired() {
        return credentialsExpired;
    }

    public void setCredentialsExpired(boolean credentialsExpired) {
        this.credentialsExpired = credentialsExpired;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public String getPasswordStrength() {
        return passwordStrength;
    }

    public void setPasswordStrength(String passwordStrength) {
        this.passwordStrength = passwordStrength;
    }

    public LocalDateTime getLastPasswordChange() {
        return lastPasswordChange;
    }

    public void setLastPasswordChange(LocalDateTime lastPasswordChange) {
        this.lastPasswordChange = lastPasswordChange;
    }

    public Integer getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public void setFailedLoginAttempts(Integer failedLoginAttempts) {
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public boolean isTwoFactorEnabled() {
        return twoFactorEnabled;
    }

    public void setTwoFactorEnabled(boolean twoFactorEnabled) {
        this.twoFactorEnabled = twoFactorEnabled;
    }

    public String getOtpSecret() {
        return otpSecret;
    }

    public void setOtpSecret(String otpSecret) {
        this.otpSecret = otpSecret;
    }

    public String getRecoveryEmail() {
        return recoveryEmail;
    }

    public void setRecoveryEmail(String recoveryEmail) {
        this.recoveryEmail = recoveryEmail;
    }

    public boolean isTrustedDevice() {
        return trustedDevice;
    }

    public void setTrustedDevice(boolean trustedDevice) {
        this.trustedDevice = trustedDevice;
    }

    public String getLastDevice() {
        return lastDevice;
    }

    public void setLastDevice(String lastDevice) {
        this.lastDevice = lastDevice;
    }

    public String getLastIpAddress() {
        return lastIpAddress;
    }

    public void setLastIpAddress(String lastIpAddress) {
        this.lastIpAddress = lastIpAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }

    public LocalDateTime getLastLogout() {
        return lastLogout;
    }

    public void setLastLogout(LocalDateTime lastLogout) {
        this.lastLogout = lastLogout;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }

    public Integer getLoginCount() {
        return loginCount;
    }

    public void setLoginCount(Integer loginCount) {
        this.loginCount = loginCount;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public boolean isEmailNotification() {
        return emailNotification;
    }

    public void setEmailNotification(boolean emailNotification) {
        this.emailNotification = emailNotification;
    }

    public boolean isSecurityNotification() {
        return securityNotification;
    }

    public void setSecurityNotification(boolean securityNotification) {
        this.securityNotification = securityNotification;
    }

    public boolean isMarketingNotification() {
        return marketingNotification;
    }

    public void setMarketingNotification(boolean marketingNotification) {
        this.marketingNotification = marketingNotification;
    }

    public boolean isSpamFilterEnabled() {
        return spamFilterEnabled;
    }

    public void setSpamFilterEnabled(boolean spamFilterEnabled) {
        this.spamFilterEnabled = spamFilterEnabled;
    }

    public boolean isAiAssistantEnabled() {
        return aiAssistantEnabled;
    }

    public void setAiAssistantEnabled(boolean aiAssistantEnabled) {
        this.aiAssistantEnabled = aiAssistantEnabled;
    }

    public boolean isAutoReplyEnabled() {
        return autoReplyEnabled;
    }

    public void setAutoReplyEnabled(boolean autoReplyEnabled) {
        this.autoReplyEnabled = autoReplyEnabled;
    }

    public boolean isEmailEncryptionEnabled() {
        return emailEncryptionEnabled;
    }

    public void setEmailEncryptionEnabled(boolean emailEncryptionEnabled) {
        this.emailEncryptionEnabled = emailEncryptionEnabled;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }
}
