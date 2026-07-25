package com.Minimail.backend.dto;

public class UserResponse {

    private Integer id;
    private String fullName;
    private String email;
    private String profileImage;
    private boolean active;
    private boolean twoFactorEnabled;
    private String recoveryEmail;
    private boolean accountLocked;
    private String language;
    private boolean emailNotification;
    private boolean securityNotification;


    public UserResponse(
            Integer id,
            String fullName,
            String email,
            String profileImage,
            boolean active,
            boolean twoFactorEnabled,
            String recoveryEmail,
            boolean accountLocked,
            String language,
            boolean emailNotification,
            boolean securityNotification
    ){

        this.id=id;
        this.fullName=fullName;
        this.email=email;
        this.profileImage=profileImage;
        this.active=active;
        this.twoFactorEnabled=twoFactorEnabled;
        this.recoveryEmail=recoveryEmail;
        this.accountLocked=accountLocked;
        this.language=language;
        this.emailNotification=emailNotification;
        this.securityNotification=securityNotification;

    }


    public Integer getId(){
        return id;
    }

    public String getFullName(){
        return fullName;
    }

    public String getEmail(){
        return email;
    }

    public String getProfileImage(){
        return profileImage;
    }

    public boolean isActive(){
        return active;
    }

    public boolean isTwoFactorEnabled(){
        return twoFactorEnabled;
    }

    public String getRecoveryEmail(){
        return recoveryEmail;
    }

    public boolean isAccountLocked(){
        return accountLocked;
    }

    public String getLanguage(){
        return language;
    }

    public boolean isEmailNotification(){
        return emailNotification;
    }

    public boolean isSecurityNotification(){
        return securityNotification;
    }

}