package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_tone")
public class AITone {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    @Column(columnDefinition="TEXT")
    private String originalText;


    @Column(columnDefinition="TEXT")
    private String changedText;


    private String tone;


    private LocalDateTime createdAt;



    public AITone(){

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



    public String getChangedText() {
        return changedText;
    }


    public void setChangedText(String changedText) {
        this.changedText=changedText;
    }



    public String getTone() {
        return tone;
    }


    public void setTone(String tone) {
        this.tone=tone;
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