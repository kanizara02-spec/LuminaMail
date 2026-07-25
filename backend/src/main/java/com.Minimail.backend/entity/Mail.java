package com.Minimail.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mails")
public class Mail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ===============================
    // Sender Receiver Information
    // ===============================

    private String senderEmail;

    private String receiverEmail;


    // ===============================
    // Mail Content
    // ===============================

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String message;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "folder_id")
    private MailFolder folder;

    // ===============================
    // Basic Mail Features
    // ===============================

    private boolean starred = false;

    private boolean deleted = false;

    private boolean archived = false;

    private boolean draft = false;

    private boolean read = false;

    private boolean important = false;

    private boolean spam = false;
    private boolean autoFiltered = false;

    private String matchedRule;


    // ===============================
    // Attachment Management
    // ===============================

    private String attachmentName;

    private String attachmentPath;

    private boolean virusScanned = false;

    private String virusStatus;


    // ===============================
    // Time Management
    // ===============================

    private LocalDateTime sentAt = LocalDateTime.now();

    private LocalDateTime lastEditedAt = LocalDateTime.now();

    private LocalDateTime scheduledAt;

    private LocalDateTime deletedAt;

    private LocalDateTime readAt;

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();


    // ===============================
    // Draft / Scheduling Support
    // ===============================

    private boolean scheduled = false;


    // ===============================
    // Thread / Conversation Support
    // ===============================

    private String threadId;

    private String conversationId;

    private Long replyToMailId;

    private boolean forwarded = false;

    private String messageType;


    // ===============================
    // Labels & Categories
    // ===============================

    private String label;

    private String category;


    // ===============================
    // AI Ready Features
    // ===============================

    @Column(columnDefinition = "TEXT")
    private String aiSummary;

    private Double aiPriorityScore;

    private Double aiSpamScore;

    private Double aiPhishingScore;


    // ===============================
    // Security Features
    // ===============================

    private boolean encrypted = false;

    private String encryptionKey;


    public Mail() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getSenderEmail() {
        return senderEmail;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }


    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
    public MailFolder getFolder() {

        return folder;

    }

    public void setFolder(MailFolder folder) {

        this.folder = folder;

    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    public boolean isStarred() {
        return starred;
    }

    public void setStarred(boolean starred) {
        this.starred = starred;
    }


    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }


    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }
    @PrePersist
    public void onCreate() {

        if (createdAt == null) {

            createdAt = LocalDateTime.now();

        }

        updatedAt = LocalDateTime.now();

    }


    public boolean isDraft() {
        return draft;
    }

    public void setDraft(boolean draft) {
        this.draft = draft;
    }


    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }


    public boolean isImportant() {
        return important;
    }

    public void setImportant(boolean important) {
        this.important = important;
    }


    public boolean isSpam() {
        return spam;
    }

    public void setSpam(boolean spam) {
        this.spam = spam;
    }


    public String getAttachmentName() {
        return attachmentName;
    }

    public void setAttachmentName(String attachmentName) {
        this.attachmentName = attachmentName;
    }


    public String getAttachmentPath() {
        return attachmentPath;
    }

    public void setAttachmentPath(String attachmentPath) {
        this.attachmentPath = attachmentPath;
    }


    public boolean isVirusScanned() {
        return virusScanned;
    }

    public void setVirusScanned(boolean virusScanned) {
        this.virusScanned = virusScanned;
    }


    public String getVirusStatus() {
        return virusStatus;
    }

    public void setVirusStatus(String virusStatus) {
        this.virusStatus = virusStatus;
    }


    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }


    public LocalDateTime getLastEditedAt() {
        return lastEditedAt;
    }

    public void setLastEditedAt(LocalDateTime lastEditedAt) {
        this.lastEditedAt = lastEditedAt;
    }


    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }


    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }


    public LocalDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTime readAt) {
        this.readAt = readAt;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


    public boolean isScheduled() {
        return scheduled;
    }

    public void setScheduled(boolean scheduled) {
        this.scheduled = scheduled;
    }


    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }


    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }


    public Long getReplyToMailId() {
        return replyToMailId;
    }

    public void setReplyToMailId(Long replyToMailId) {
        this.replyToMailId = replyToMailId;
    }


    public boolean isForwarded() {
        return forwarded;
    }

    public void setForwarded(boolean forwarded) {
        this.forwarded = forwarded;
    }


    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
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


    public String getAiSummary() {
        return aiSummary;
    }

    public void setAiSummary(String aiSummary) {
        this.aiSummary = aiSummary;
    }


    public Double getAiPriorityScore() {
        return aiPriorityScore;
    }

    public void setAiPriorityScore(Double aiPriorityScore) {
        this.aiPriorityScore = aiPriorityScore;
    }


    public Double getAiSpamScore() {
        return aiSpamScore;
    }

    public void setAiSpamScore(Double aiSpamScore) {
        this.aiSpamScore = aiSpamScore;
    }


    public Double getAiPhishingScore() {
        return aiPhishingScore;
    }

    public void setAiPhishingScore(Double aiPhishingScore) {
        this.aiPhishingScore = aiPhishingScore;
    }


    public boolean isEncrypted() {
        return encrypted;
    }

    public void setEncrypted(boolean encrypted) {
        this.encrypted = encrypted;
    }


    public String getEncryptionKey() {
        return encryptionKey;
    }

    public void setEncryptionKey(String encryptionKey) {
        this.encryptionKey = encryptionKey;
    }
}