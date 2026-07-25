package com.Minimail.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mail_rules")
public class MailRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ownerEmail;

    private String ruleName;

    // Conditions
    private String senderContains;

    private String subjectContains;

    private String messageContains;

    // Actions
    private boolean markImportant;

    private boolean markSpam;

    private boolean archiveMail;

    private boolean starMail;

    private String label;

    private String category;

    private boolean enabled = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public MailRule() {
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getSenderContains() {
        return senderContains;
    }

    public void setSenderContains(String senderContains) {
        this.senderContains = senderContains;
    }

    public String getSubjectContains() {
        return subjectContains;
    }

    public void setSubjectContains(String subjectContains) {
        this.subjectContains = subjectContains;
    }

    public String getMessageContains() {
        return messageContains;
    }

    public void setMessageContains(String messageContains) {
        this.messageContains = messageContains;
    }

    public boolean isMarkImportant() {
        return markImportant;
    }

    public void setMarkImportant(boolean markImportant) {
        this.markImportant = markImportant;
    }

    public boolean isMarkSpam() {
        return markSpam;
    }

    public void setMarkSpam(boolean markSpam) {
        this.markSpam = markSpam;
    }

    public boolean isArchiveMail() {
        return archiveMail;
    }

    public void setArchiveMail(boolean archiveMail) {
        this.archiveMail = archiveMail;
    }

    public boolean isStarMail() {
        return starMail;
    }

    public void setStarMail(boolean starMail) {
        this.starMail = starMail;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}