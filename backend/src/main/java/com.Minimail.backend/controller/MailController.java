package com.Minimail.backend.controller;

import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import com.Minimail.backend.dto.ReplyMailRequest;
import com.Minimail.backend.dto.ForwardMailRequest;
import com.Minimail.backend.entity.MailFolder;
import com.Minimail.backend.service.MailFolderService;
@RestController
@RequestMapping("/api/mail")
@CrossOrigin(origins = "http://localhost:5173")
public class MailController {


    @Autowired
    private MailService mailService;
    @Autowired
    private MailFolderService mailFolderService;


    @PostMapping("/send")
    public Mail sendMail(
            @RequestParam("receiverEmail") String receiverEmail,
            @RequestParam("subject") String subject,
            @RequestParam("message") String message,
            @RequestParam(value = "file", required = false) MultipartFile file,
            Authentication authentication
    ) throws IOException {

        return mailService.sendMail(
                authentication.getName(),
                receiverEmail,
                subject,
                message,
                file
        );
    }


    @PostMapping("/draft")
    public Mail saveDraft(
            @RequestParam(value = "receiverEmail", required = false) String receiverEmail,
            @RequestParam(value = "subject", required = false) String subject,
            @RequestParam(value = "message", required = false) String message,
            Authentication authentication
    ) {

        return mailService.saveDraft(
                authentication.getName(),
                receiverEmail,
                subject,
                message
        );
    }


    @PutMapping("/draft/{id}")
    public Mail updateDraft(
            @PathVariable Long id,
            @RequestParam(value = "receiverEmail", required = false) String receiverEmail,
            @RequestParam(value = "subject", required = false) String subject,
            @RequestParam(value = "message", required = false) String message
    ) {

        return mailService.updateDraft(
                id,
                receiverEmail,
                subject,
                message
        );
    }


    @PutMapping("/send-draft/{id}")
    public Mail sendDraft(@PathVariable Long id) {

        return mailService.sendDraft(id);
    }


    @PostMapping("/schedule/{id}")
    public Mail scheduleMail(
            @PathVariable Long id,
            @RequestParam LocalDateTime scheduleTime
    ) {

        return mailService.scheduleMail(id, scheduleTime);
    }


    @GetMapping("/scheduled")
    public List<Mail> scheduledMails() {

        return mailService.getScheduledMails();
    }


    @GetMapping("/inbox")
    public List<Mail> inbox(Authentication authentication) {

        return mailService.getInbox(authentication.getName());
    }




    @GetMapping("/sent")
    public List<Mail> sent(Authentication authentication) {

        return mailService.getSent(authentication.getName());
    }


    @GetMapping("/drafts")
    public List<Mail> drafts(Authentication authentication) {

        return mailService.getDrafts(authentication.getName());
    }


    @PutMapping("/star/{id}")
    public Mail starMail(@PathVariable Long id) {

        return mailService.starMail(id);
    }


    @GetMapping("/starred")
    public List<Mail> starred(Authentication authentication) {

        return mailService.getStarred(authentication.getName());
    }


    @PutMapping("/delete/{id}")
    public Mail deleteMail(@PathVariable Long id) {

        return mailService.deleteMail(id);
    }


    @GetMapping("/trash")
    public List<Mail> trash(Authentication authentication) {

        return mailService.getTrash(authentication.getName());
    }


    @PutMapping("/archive/{id}")
    public Mail archiveMail(@PathVariable Long id) {

        return mailService.archiveMail(id);
    }


    @PutMapping("/read/{id}")
    public Mail markAsRead(@PathVariable Long id) {

        return mailService.markAsRead(id);
    }


    @PutMapping("/label/{id}")
    public Mail updateLabel(
            @PathVariable Long id,
            @RequestParam String label
    ) {

        return mailService.updateLabel(id, label);
    }


    @PutMapping("/category/{id}")
    public Mail updateCategory(
            @PathVariable Long id,
            @RequestParam String category
    ) {

        return mailService.updateCategory(id, category);
    }


    @PutMapping("/important/{id}")
    public Mail markImportant(@PathVariable Long id) {

        return mailService.markImportant(id);
    }


    @PutMapping("/spam/{id}")
    public Mail markSpam(@PathVariable Long id) {

        return mailService.markSpam(id);
    }


    @GetMapping("/thread/{threadId}")
    public List<Mail> getThread(
            @PathVariable String threadId
    ) {

        return mailService.getThread(threadId);
    }


    @PutMapping("/ai/summary/{id}")
    public Mail updateAISummary(
            @PathVariable Long id,
            @RequestParam String summary
    ) {

        return mailService.updateAISummary(id, summary);
    }


    @PutMapping("/ai/score/{id}")
    public Mail updateAIScores(
            @PathVariable Long id,
            @RequestParam Double priorityScore,
            @RequestParam Double spamScore,
            @RequestParam Double phishingScore
    ) {

        return mailService.updateAIScores(
                id,
                priorityScore,
                spamScore,
                phishingScore
        );
    }
    @GetMapping("/search/subject")
    public List<Mail> searchSubject(
            @RequestParam String keyword,
            Authentication authentication
    ) {

        return mailService.searchBySubject(
                authentication.getName(),
                keyword
        );

    }

    @GetMapping("/search/message")
    public List<Mail> searchMessage(
            @RequestParam String keyword,
            Authentication authentication
    ) {

        return mailService.searchByMessage(
                authentication.getName(),
                keyword
        );

    }

    @GetMapping("/search/sender")
    public List<Mail> searchSender(
            @RequestParam String keyword,
            Authentication authentication
    ) {

        return mailService.searchBySender(
                authentication.getName(),
                keyword
        );

    }

    @GetMapping("/search/attachment")
    public List<Mail> searchAttachment(
            @RequestParam String keyword,
            Authentication authentication
    ) {

        return mailService.searchAttachment(
                authentication.getName(),
                keyword
        );

    }
    @PostMapping("/reply/{mailId}")
    public Mail replyMail(
            @PathVariable Long mailId,
            @RequestBody ReplyMailRequest request,
            Authentication authentication
    ) {

        return mailService.replyMail(
                mailId,
                authentication.getName(),
                request.getReceiverEmail(),
                request.getSubject(),
                request.getMessage()
        );

    }
    @PostMapping("/forward/{mailId}")
    public Mail forwardMail(
            @PathVariable Long mailId,
            @RequestBody ForwardMailRequest request,
            Authentication authentication
    ) {

        return mailService.forwardMail(
                mailId,
                authentication.getName(),
                request.getReceiverEmail()
        );

    }


    @PutMapping("/restore/{id}")
    public Mail restoreMail(
            @PathVariable Long id
    ) {

        return mailService.restoreFromTrash(id);

    }


    @DeleteMapping("/permanent/{id}")
    public void permanentlyDelete(
            @PathVariable Long id
    ) {

        mailService.permanentlyDelete(id);

    }


    @GetMapping("/dashboard")
    public Map<String, Long> dashboard(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return Map.of(
                "totalEmails", mailService.getTotalEmails(email),
                "unreadEmails", mailService.getUnreadEmails(email),
                "draftCount", mailService.getDraftCount(email),
                "spamCount", mailService.getSpamCount(email),
                "trashCount", mailService.getTrashCount(email)
        );
    }
    // ===============================
// Folder APIs
// ===============================

    @PostMapping("/folder/create")
    public MailFolder createFolder(
            @RequestParam Integer userId,
            @RequestParam String folderName
    ) {

        return mailFolderService.createFolder(
                userId,
                folderName
        );

    }

    @GetMapping("/folder/all/{userId}")
    public List<MailFolder> getFolders(
            @PathVariable Integer userId
    ) {

        return mailFolderService.getFolders(userId);

    }

    @PutMapping("/folder/{folderId}")
    public MailFolder renameFolder(
            @PathVariable Long folderId,
            @RequestParam String folderName
    ) {

        return mailFolderService.renameFolder(
                folderId,
                folderName
        );

    }

    @DeleteMapping("/folder/{folderId}")
    public void deleteFolder(
            @PathVariable Long folderId
    ) {

        mailFolderService.deleteFolder(folderId);

    }

    @PutMapping("/folder/move/{mailId}")
    public Mail moveMail(
            @PathVariable Long mailId,
            @RequestParam Long folderId
    ) {

        return mailFolderService.moveMail(
                mailId,
                folderId
        );

    }

    @GetMapping("/folder/mails/{folderId}")
    public List<Mail> getFolderMails(
            @PathVariable Long folderId
    ) {

        return mailFolderService.getFolderMails(folderId);

    }
}