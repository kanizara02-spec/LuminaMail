package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;



@Entity
@Table(name = "security_audit")
public class SecurityAudit {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    private String email;



    private String action;



    private String description;



    private String ipAddress;



    private LocalDateTime createdAt;




    public SecurityAudit(){

    }




    public Long getId(){
        return id;
    }


    public void setId(Long id){
        this.id = id;
    }




    public String getEmail(){
        return email;
    }


    public void setEmail(String email){
        this.email = email;
    }




    public String getAction(){
        return action;
    }


    public void setAction(String action){
        this.action = action;
    }




    public String getDescription(){
        return description;
    }


    public void setDescription(String description){
        this.description = description;
    }




    public String getIpAddress(){
        return ipAddress;
    }


    public void setIpAddress(String ipAddress){
        this.ipAddress = ipAddress;
    }




    public LocalDateTime getCreatedAt(){
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }





    @PrePersist
    public void onCreate(){

        createdAt = LocalDateTime.now();

    }


}