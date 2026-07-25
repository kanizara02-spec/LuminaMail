package com.Minimail.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "ai_analysis")
public class AIAnalysis {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long mailId;


    @Column(columnDefinition = "TEXT")
    private String summary;


    private Double priorityScore;


    private Double spamScore;


    private Double phishingScore;


    private String detectedTone;


    private String detectedLanguage;


    private LocalDateTime createdAt;



    public AIAnalysis(){

    }



    public Long getId() {

        return id;

    }


    public void setId(Long id) {

        this.id = id;

    }



    public Long getMailId() {

        return mailId;

    }


    public void setMailId(Long mailId) {

        this.mailId = mailId;

    }



    public String getSummary() {

        return summary;

    }


    public void setSummary(String summary) {

        this.summary = summary;

    }



    public Double getPriorityScore() {

        return priorityScore;

    }


    public void setPriorityScore(Double priorityScore) {

        this.priorityScore = priorityScore;

    }



    public Double getSpamScore() {

        return spamScore;

    }


    public void setSpamScore(Double spamScore) {

        this.spamScore = spamScore;

    }



    public Double getPhishingScore() {

        return phishingScore;

    }


    public void setPhishingScore(Double phishingScore) {

        this.phishingScore = phishingScore;

    }



    public String getDetectedTone() {

        return detectedTone;

    }


    public void setDetectedTone(String detectedTone) {

        this.detectedTone = detectedTone;

    }



    public String getDetectedLanguage() {

        return detectedLanguage;

    }


    public void setDetectedLanguage(String detectedLanguage) {

        this.detectedLanguage = detectedLanguage;

    }



    public LocalDateTime getCreatedAt() {

        return createdAt;

    }


    public void setCreatedAt(LocalDateTime createdAt) {

        this.createdAt = createdAt;

    }



    @PrePersist
    public void onCreate(){

        createdAt = LocalDateTime.now();

    }

}