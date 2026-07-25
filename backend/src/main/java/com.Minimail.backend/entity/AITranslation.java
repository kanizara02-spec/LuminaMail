package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_translation")
public class AITranslation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    @Column(columnDefinition="TEXT")
    private String originalText;


    @Column(columnDefinition="TEXT")
    private String translatedText;


    private String sourceLanguage;


    private String targetLanguage;


    private LocalDateTime createdAt;



    public AITranslation(){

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



    public String getOriginalText() {
        return originalText;
    }


    public void setOriginalText(String originalText) {
        this.originalText=originalText;
    }



    public String getTranslatedText() {
        return translatedText;
    }


    public void setTranslatedText(String translatedText) {
        this.translatedText=translatedText;
    }



    public String getSourceLanguage() {
        return sourceLanguage;
    }


    public void setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage=sourceLanguage;
    }



    public String getTargetLanguage() {
        return targetLanguage;
    }


    public void setTargetLanguage(String targetLanguage) {
        this.targetLanguage=targetLanguage;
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