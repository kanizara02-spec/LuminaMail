package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_email_writer")
public class AIEmailWriter {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    private String purpose;


    @Column(columnDefinition="TEXT")
    private String inputText;


    @Column(columnDefinition="TEXT")
    private String generatedEmail;


    private String tone;


    private LocalDateTime createdAt;



    public AIEmailWriter(){

    }



    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getUserEmail() {
        return userEmail;
    }


    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }


    public String getPurpose() {
        return purpose;
    }


    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }


    public String getInputText() {
        return inputText;
    }


    public void setInputText(String inputText) {
        this.inputText = inputText;
    }


    public String getGeneratedEmail() {
        return generatedEmail;
    }


    public void setGeneratedEmail(String generatedEmail) {
        this.generatedEmail = generatedEmail;
    }


    public String getTone() {
        return tone;
    }


    public void setTone(String tone) {
        this.tone = tone;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }



    @PrePersist
    public void create(){

        createdAt = LocalDateTime.now();

    }

}