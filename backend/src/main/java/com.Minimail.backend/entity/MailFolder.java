package com.Minimail.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mail_folders")
public class MailFolder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String folderName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "folder")
    private List<Mail> mails = new ArrayList<>();

    private LocalDateTime createdAt;

    public MailFolder() {
    }

    public Long getId() {

        return id;

    }

    public void setId(Long id) {

        this.id = id;

    }

    public String getFolderName() {

        return folderName;

    }

    public void setFolderName(String folderName) {

        this.folderName = folderName;

    }

    public User getUser() {

        return user;

    }

    public void setUser(User user) {

        this.user = user;

    }

    public List<Mail> getMails() {

        return mails;

    }

    public void setMails(List<Mail> mails) {

        this.mails = mails;

    }

    public LocalDateTime getCreatedAt() {

        return createdAt;

    }

    public void setCreatedAt(LocalDateTime createdAt) {

        this.createdAt = createdAt;

    }

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

    }

}