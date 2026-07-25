package com.Minimail.backend.repository;

import com.Minimail.backend.entity.Mail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MailRepository extends JpaRepository<Mail, Long> {


    // ===============================
    // Inbox
    // ===============================
    List<Mail> findByReceiverEmailAndDeletedFalseAndDraftFalseOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Sent
    // ===============================
    List<Mail> findBySenderEmailAndDraftFalseOrderBySentAtDesc(
            String senderEmail
    );


    // ===============================
    // Draft System
    // ===============================
    List<Mail> findBySenderEmailAndDraftTrueOrderByLastEditedAtDesc(
            String senderEmail
    );


    // ===============================
    // Starred Mails
    // ===============================
    List<Mail> findByReceiverEmailAndStarredTrueAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Trash
    // ===============================
    List<Mail> findByReceiverEmailAndDeletedTrueOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Archive
    // ===============================
    List<Mail> findByReceiverEmailAndArchivedTrueOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Unread Mail
    // ===============================
    List<Mail> findByReceiverEmailAndReadFalseAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Scheduled Mail
    // ===============================
    List<Mail> findByDraftFalseAndScheduledAtBefore(
            LocalDateTime time
    );


    // ===============================
    // Priority Mail
    // ===============================
    List<Mail> findByReceiverEmailAndImportantTrueAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Spam Mail
    // ===============================
    List<Mail> findByReceiverEmailAndSpamTrueOrderBySentAtDesc(
            String receiverEmail
    );


    // ===============================
    // Category Support
    // ===============================
    List<Mail> findByReceiverEmailAndCategoryAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String category
    );


    // ===============================
    // Label Support
    // ===============================
    List<Mail> findByReceiverEmailAndLabelAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String label
    );


    // ===============================
    // Thread / Conversation View
    // ===============================
    List<Mail> findByThreadIdOrderBySentAtAsc(
            String threadId
    );


    List<Mail> findByConversationIdOrderBySentAtAsc(
            String conversationId
    );


    // ===============================
    // Reply Chain
    // ===============================
    List<Mail> findByReplyToMailIdOrderBySentAtAsc(
            Long replyToMailId
    );


    // ===============================
    // AI Priority Detection
    // ===============================
    List<Mail> findByReceiverEmailAndAiPriorityScoreGreaterThanOrderBySentAtDesc(
            String receiverEmail,
            Double score
    );


    // ===============================
    // AI Spam Detection
    // ===============================
    List<Mail> findByReceiverEmailAndAiSpamScoreGreaterThanOrderBySentAtDesc(
            String receiverEmail,
            Double score
    );


    // ===============================
    // AI Phishing Detection
    // ===============================
    List<Mail> findByReceiverEmailAndAiPhishingScoreGreaterThanOrderBySentAtDesc(
            String receiverEmail,
            Double score
    );


    // ===============================
    // Attachment Security
    // ===============================
    List<Mail> findByVirusScannedFalseOrderByCreatedAtDesc();


    // ===============================
    // Dashboard Statistics
    // ===============================

    long countByReceiverEmailAndDeletedFalse(
            String receiverEmail
    );


    long countByReceiverEmailAndReadFalseAndDeletedFalse(
            String receiverEmail
    );


    long countBySenderEmailAndDraftTrue(
            String senderEmail
    );


    long countByReceiverEmailAndSpamTrue(
            String receiverEmail
    );


    long countByReceiverEmailAndDeletedTrue(
            String receiverEmail
    );
    List<Mail> findByReceiverEmailAndSubjectContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String subject
    );

    List<Mail> findByReceiverEmailAndMessageContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String message
    );

    List<Mail> findByReceiverEmailAndSenderEmailContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String senderEmail
    );

    List<Mail> findByReceiverEmailAndAttachmentNameContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
            String receiverEmail,
            String attachmentName
    );
    List<Mail> findByFolderIdOrderBySentAtDesc(Long folderId);


}
