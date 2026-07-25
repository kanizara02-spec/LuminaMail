package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_attachment_summary")
public class AIAttachmentSummary {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    private Long mailId;


    private String fileName;


    private String fileType;


    @Column(columnDefinition="TEXT")
    private String extractedText;


    @Column(columnDefinition="TEXT")
    private String summary;


    private LocalDateTime createdAt;



    public AIAttachmentSummary(){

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



    public Long getMailId() {
        return mailId;
    }


    public void setMailId(Long mailId) {
        this.mailId=mailId;
    }



    public String getFileName() {
        return fileName;
    }


    public void setFileName(String fileName) {
        this.fileName=fileName;
    }



    public String getFileType() {
        return fileType;
    }


    public void setFileType(String fileType) {
        this.fileType=fileType;
    }



    public String getExtractedText() {
        return extractedText;
    }


    public void setExtractedText(String extractedText) {
        this.extractedText=extractedText;
    }



    public String getSummary() {
        return summary;
    }


    public void setSummary(String summary) {
        this.summary=summary;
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