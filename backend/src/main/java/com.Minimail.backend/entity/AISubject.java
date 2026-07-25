package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_subject")
public class AISubject {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    @Column(columnDefinition="TEXT")
    private String emailContent;


    @Column(columnDefinition="TEXT")
    private String generatedSubject;


    private String category;


    private LocalDateTime createdAt;



    public AISubject(){

    }



    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id=id;
    }



    public String getUserEmail() {
        return userEmail;
    }


    public void setUserEmail(String userEmail) {
        this.userEmail=userEmail;
    }



    public String getEmailContent() {
        return emailContent;
    }


    public void setEmailContent(String emailContent) {
        this.emailContent=emailContent;
    }



    public String getGeneratedSubject() {
        return generatedSubject;
    }


    public void setGeneratedSubject(String generatedSubject) {
        this.generatedSubject=generatedSubject;
    }



    public String getCategory() {
        return category;
    }


    public void setCategory(String category) {
        this.category=category;
    }



    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt=createdAt;
    }



    @PrePersist
    public void onCreate(){

        createdAt=LocalDateTime.now();

    }

}