package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_grammar")
public class AIGrammar {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    @Column(columnDefinition="TEXT")
    private String originalText;


    @Column(columnDefinition="TEXT")
    private String correctedText;


    private String language;


    private LocalDateTime createdAt;



    public AIGrammar(){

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



    public String getCorrectedText() {
        return correctedText;
    }


    public void setCorrectedText(String correctedText) {
        this.correctedText=correctedText;
    }



    public String getLanguage() {
        return language;
    }


    public void setLanguage(String language) {
        this.language=language;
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