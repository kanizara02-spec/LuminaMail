package com.Minimail.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "login_history")
public class LoginHistory {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String email;


    private String ipAddress;


    private String deviceName;


    private String browser;


    private String location;


    private boolean successful;


    private LocalDateTime loginTime;


    private LocalDateTime logoutTime;



    public LoginHistory() {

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



    public String getIpAddress() {
        return ipAddress;
    }


    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }



    public String getDeviceName() {
        return deviceName;
    }


    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }



    public String getBrowser() {
        return browser;
    }


    public void setBrowser(String browser) {
        this.browser = browser;
    }



    public String getLocation() {
        return location;
    }


    public void setLocation(String location) {
        this.location = location;
    }



    public boolean isSuccessful() {
        return successful;
    }


    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }



    public LocalDateTime getLoginTime() {
        return loginTime;
    }


    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }



    public LocalDateTime getLogoutTime() {
        return logoutTime;
    }


    public void setLogoutTime(LocalDateTime logoutTime) {
        this.logoutTime = logoutTime;
    }



    @PrePersist
    public void onCreate(){

        loginTime = LocalDateTime.now();

    }

}