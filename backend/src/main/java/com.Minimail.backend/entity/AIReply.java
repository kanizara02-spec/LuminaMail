package com.Minimail.backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name="ai_reply")
public class AIReply {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String userEmail;


    private Long mailId;


    @Column(columnDefinition="TEXT")
    private String receivedMessage;


    @Column(columnDefinition="TEXT")
    private String generatedReply;


    private String replyTone;


    private LocalDateTime createdAt;



    public AIReply(){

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



    public String getReceivedMessage() {
        return receivedMessage;
    }


    public void setReceivedMessage(String receivedMessage) {
        this.receivedMessage=receivedMessage;
    }



    public String getGeneratedReply() {
        return generatedReply;
    }


    public void setGeneratedReply(String generatedReply) {
        this.generatedReply=generatedReply;
    }



    public String getReplyTone() {
        return replyTone;
    }


    public void setReplyTone(String replyTone) {
        this.replyTone=replyTone;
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