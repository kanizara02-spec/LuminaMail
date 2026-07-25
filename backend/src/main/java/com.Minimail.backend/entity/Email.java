package com.Minimail.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="emails")
public class Email {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private int senderId;

    private int receiverId;


    private String cc;

    private String bcc;


    private String subject;


    @Column(columnDefinition="LONGTEXT")
    private String message;


    private String attachment;


    private boolean readStatus;


    private boolean starred;


    private String folder;


    private boolean deleted;


    private LocalDateTime sentAt;



    public Email(){}



    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }


    public int getSenderId(){
        return senderId;
    }

    public void setSenderId(int senderId){
        this.senderId=senderId;
    }


    public int getReceiverId(){
        return receiverId;
    }

    public void setReceiverId(int receiverId){
        this.receiverId=receiverId;
    }


    public String getCc(){
        return cc;
    }

    public void setCc(String cc){
        this.cc=cc;
    }


    public String getBcc(){
        return bcc;
    }

    public void setBcc(String bcc){
        this.bcc=bcc;
    }


    public String getSubject(){
        return subject;
    }

    public void setSubject(String subject){
        this.subject=subject;
    }


    public String getMessage(){
        return message;
    }

    public void setMessage(String message){
        this.message=message;
    }


    public String getAttachment(){
        return attachment;
    }

    public void setAttachment(String attachment){
        this.attachment=attachment;
    }


    public boolean isReadStatus(){
        return readStatus;
    }

    public void setReadStatus(boolean readStatus){
        this.readStatus=readStatus;
    }


    public boolean isStarred(){
        return starred;
    }

    public void setStarred(boolean starred){
        this.starred=starred;
    }


    public String getFolder(){
        return folder;
    }

    public void setFolder(String folder){
        this.folder=folder;
    }


    public boolean isDeleted(){
        return deleted;
    }

    public void setDeleted(boolean deleted){
        this.deleted=deleted;
    }


    public LocalDateTime getSentAt(){
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt){
        this.sentAt=sentAt;
    }

}