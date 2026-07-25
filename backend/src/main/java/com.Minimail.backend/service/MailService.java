package com.Minimail.backend.service;

import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.repository.MailRepository;
import com.Minimail.backend.service.MailRuleService;
import com.Minimail.backend.service.UndoSendService;
import com.Minimail.backend.service.MailTemplateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
public class MailService {


    @Autowired
    private MailRepository mailRepository;

    @Autowired
    private MailRuleService mailRuleService;

    @Autowired
    private UndoSendService undoSendService;

    @Autowired
    private MailTemplateService mailTemplateService;



    public Mail sendMail(
            String senderEmail,
            String receiverEmail,
            String subject,
            String message,
            MultipartFile file
    ) throws IOException {


        Mail mail = new Mail();

        mail.setSenderEmail(senderEmail);
        mail.setReceiverEmail(receiverEmail);

        mail.setSubject(subject);
        mail.setMessage(message);

        mail.setSentAt(LocalDateTime.now());
        mail.setCreatedAt(LocalDateTime.now());
        mail.setUpdatedAt(LocalDateTime.now());
        mail.setLastEditedAt(LocalDateTime.now());


        mail.setDraft(false);
        mail.setDeleted(false);
        mail.setArchived(false);
        mail.setRead(false);
        mail.setSpam(false);


        mail.setThreadId(UUID.randomUUID().toString());
        mail.setConversationId(UUID.randomUUID().toString());

        mail.setMessageType("MAIL");



        if(file != null && !file.isEmpty()){


            String uploadFolder = "uploads/";

            Files.createDirectories(
                    Paths.get(uploadFolder)
            );


            String filePath =
                    uploadFolder + file.getOriginalFilename();


            Files.write(
                    Paths.get(filePath),
                    file.getBytes()
            );


            mail.setAttachmentName(
                    file.getOriginalFilename()
            );


            mail.setAttachmentPath(
                    filePath
            );


            mail.setVirusScanned(false);
        }



        mailRuleService.applyRules(mail);


        Mail savedMail =
                mailRepository.save(mail);



        undoSendService.queueMail(savedMail);



        return savedMail;
    }




    public Mail saveDraft(
            String senderEmail,
            String receiverEmail,
            String subject,
            String message
    ){


        Mail draft = new Mail();


        draft.setSenderEmail(senderEmail);
        draft.setReceiverEmail(receiverEmail);

        draft.setSubject(subject);
        draft.setMessage(message);



        draft.setDraft(true);
        draft.setDeleted(false);
        draft.setArchived(false);
        draft.setRead(false);



        draft.setCreatedAt(LocalDateTime.now());
        draft.setUpdatedAt(LocalDateTime.now());
        draft.setLastEditedAt(LocalDateTime.now());



        draft.setThreadId(
                UUID.randomUUID().toString()
        );


        draft.setConversationId(
                UUID.randomUUID().toString()
        );


        draft.setMessageType("DRAFT");



        return mailRepository.save(draft);

    }





    public Mail updateDraft(
            Long id,
            String receiverEmail,
            String subject,
            String message
    ){


        Mail draft =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Draft not found")
                        );



        draft.setReceiverEmail(receiverEmail);

        draft.setSubject(subject);

        draft.setMessage(message);



        draft.setLastEditedAt(
                LocalDateTime.now()
        );


        draft.setUpdatedAt(
                LocalDateTime.now()
        );



        return mailRepository.save(draft);

    }





    public Mail sendDraft(Long id){


        Mail draft =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Draft not found")
                        );



        draft.setDraft(false);

        draft.setSentAt(
                LocalDateTime.now()
        );


        draft.setUpdatedAt(
                LocalDateTime.now()
        );


        draft.setMessageType("MAIL");



        mailRuleService.applyRules(draft);



        Mail savedDraft =
                mailRepository.save(draft);



        undoSendService.queueMail(savedDraft);



        return savedDraft;

    }





    public Mail scheduleMail(
            Long id,
            LocalDateTime scheduleTime
    ){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        mail.setScheduled(true);

        mail.setScheduledAt(scheduleTime);

        mail.setUpdatedAt(
                LocalDateTime.now()
        );



        return mailRepository.save(mail);

    }





    public List<Mail> getScheduledMails(){


        return mailRepository
                .findByDraftFalseAndScheduledAtBefore(
                        LocalDateTime.now()
                );

    }





    public List<Mail> getInbox(String email){


        return mailRepository
                .findByReceiverEmailAndDeletedFalseAndDraftFalseOrderBySentAtDesc(
                        email
                );

    }





    public List<Mail> getSent(String email){


        return mailRepository
                .findBySenderEmailAndDraftFalseOrderBySentAtDesc(
                        email
                );

    }





    public List<Mail> getDrafts(String email){


        return mailRepository
                .findBySenderEmailAndDraftTrueOrderByLastEditedAtDesc(
                        email
                );

    }
    public Mail starMail(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setStarred(!mail.isStarred());


        return mailRepository.save(mail);

    }





    public List<Mail> getStarred(String email){


        return mailRepository
                .findByReceiverEmailAndStarredTrueAndDeletedFalseOrderBySentAtDesc(
                        email
                );

    }





    public Mail deleteMail(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setDeleted(true);

        mail.setDeletedAt(
                LocalDateTime.now()
        );


        return mailRepository.save(mail);

    }





    public List<Mail> getTrash(String email){


        return mailRepository
                .findByReceiverEmailAndDeletedTrueOrderBySentAtDesc(
                        email
                );

    }





    public Mail archiveMail(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setArchived(true);


        return mailRepository.save(mail);

    }





    public Mail markAsRead(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setRead(true);

        mail.setReadAt(
                LocalDateTime.now()
        );


        return mailRepository.save(mail);

    }





    public Mail updateLabel(
            Long id,
            String label
    ){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setLabel(label);


        return mailRepository.save(mail);

    }





    public Mail updateCategory(
            Long id,
            String category
    ){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setCategory(category);


        return mailRepository.save(mail);

    }





    public Mail markImportant(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setImportant(
                !mail.isImportant()
        );


        return mailRepository.save(mail);

    }





    public Mail markSpam(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setSpam(true);


        return mailRepository.save(mail);

    }





    public Mail updateAISummary(
            Long id,
            String summary
    ){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setAiSummary(summary);


        return mailRepository.save(mail);

    }





    public Mail updateAIScores(
            Long id,
            Double priorityScore,
            Double spamScore,
            Double phishingScore
    ){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        mail.setAiPriorityScore(priorityScore);

        mail.setAiSpamScore(spamScore);

        mail.setAiPhishingScore(phishingScore);


        return mailRepository.save(mail);

    }





    public List<Mail> getThread(String threadId){


        return mailRepository
                .findByThreadIdOrderBySentAtAsc(
                        threadId
                );

    }
    public long getTotalEmails(String email){


        return mailRepository
                .countByReceiverEmailAndDeletedFalse(email);

    }





    public long getUnreadEmails(String email){


        return mailRepository
                .countByReceiverEmailAndReadFalseAndDeletedFalse(email);

    }





    public long getDraftCount(String email){


        return mailRepository
                .countBySenderEmailAndDraftTrue(email);

    }





    public long getSpamCount(String email){


        return mailRepository
                .countByReceiverEmailAndSpamTrue(email);

    }





    public long getTrashCount(String email){


        return mailRepository
                .countByReceiverEmailAndDeletedTrue(email);

    }





    public List<Mail> searchBySubject(
            String email,
            String keyword
    ){


        return mailRepository
                .findByReceiverEmailAndSubjectContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
                        email,
                        keyword
                );

    }





    public List<Mail> searchByMessage(
            String email,
            String keyword
    ){


        return mailRepository
                .findByReceiverEmailAndMessageContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
                        email,
                        keyword
                );

    }





    public List<Mail> searchBySender(
            String email,
            String keyword
    ){


        return mailRepository
                .findByReceiverEmailAndSenderEmailContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
                        email,
                        keyword
                );

    }





    public List<Mail> searchAttachment(
            String email,
            String keyword
    ){


        return mailRepository
                .findByReceiverEmailAndAttachmentNameContainingIgnoreCaseAndDeletedFalseOrderBySentAtDesc(
                        email,
                        keyword
                );

    }





    public Mail replyMail(
            Long parentMailId,
            String senderEmail,
            String receiverEmail,
            String subject,
            String message
    ){


        Mail parent =
                mailRepository.findById(parentMailId)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        Mail reply = new Mail();


        reply.setSenderEmail(senderEmail);

        reply.setReceiverEmail(receiverEmail);


        reply.setSubject(subject);

        reply.setMessage(message);



        reply.setSentAt(
                LocalDateTime.now()
        );


        reply.setCreatedAt(
                LocalDateTime.now()
        );


        reply.setUpdatedAt(
                LocalDateTime.now()
        );


        reply.setLastEditedAt(
                LocalDateTime.now()
        );



        reply.setDraft(false);

        reply.setDeleted(false);

        reply.setArchived(false);

        reply.setRead(false);



        reply.setReplyToMailId(
                parent.getId()
        );


        reply.setConversationId(
                parent.getConversationId()
        );


        reply.setThreadId(
                parent.getThreadId()
        );


        reply.setMessageType("REPLY");



        mailRuleService.applyRules(reply);



        Mail savedReply =
                mailRepository.save(reply);



        undoSendService.queueMail(savedReply);



        return savedReply;

    }





    public Mail forwardMail(
            Long mailId,
            String senderEmail,
            String receiverEmail
    ){


        Mail original =
                mailRepository.findById(mailId)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        Mail forward = new Mail();



        forward.setSenderEmail(senderEmail);

        forward.setReceiverEmail(receiverEmail);



        forward.setSubject(
                "Fwd: " + original.getSubject()
        );


        forward.setMessage(
                original.getMessage()
        );



        forward.setAttachmentName(
                original.getAttachmentName()
        );


        forward.setAttachmentPath(
                original.getAttachmentPath()
        );



        forward.setDraft(false);

        forward.setDeleted(false);

        forward.setArchived(false);

        forward.setRead(false);



        forward.setSentAt(
                LocalDateTime.now()
        );


        forward.setCreatedAt(
                LocalDateTime.now()
        );


        forward.setUpdatedAt(
                LocalDateTime.now()
        );


        forward.setLastEditedAt(
                LocalDateTime.now()
        );



        forward.setThreadId(
                UUID.randomUUID().toString()
        );


        forward.setConversationId(
                UUID.randomUUID().toString()
        );


        forward.setMessageType("FORWARD");



        mailRuleService.applyRules(forward);



        Mail savedForward =
                mailRepository.save(forward);



        undoSendService.queueMail(savedForward);



        return savedForward;

    }
    public Mail restoreFromTrash(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        mail.setDeleted(false);


        mail.setDeletedAt(null);



        mail.setUpdatedAt(
                LocalDateTime.now()
        );



        return mailRepository.save(mail);

    }





    public void permanentlyDelete(Long id){


        Mail mail =
                mailRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        mailRepository.delete(mail);

    }


}