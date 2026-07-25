package com.Minimail.backend.service;

import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.entity.MailFolder;
import com.Minimail.backend.entity.User;
import com.Minimail.backend.repository.MailFolderRepository;
import com.Minimail.backend.repository.MailRepository;
import com.Minimail.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailFolderService {

    @Autowired
    private MailFolderRepository mailFolderRepository;

    @Autowired
    private MailRepository mailRepository;

    @Autowired
    private UserRepository userRepository;

    // ===============================
    // Create Folder
    // ===============================

    public MailFolder createFolder(
            Integer userId,
            String folderName
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        MailFolder folder = new MailFolder();

        folder.setFolderName(folderName);
        folder.setUser(user);

        return mailFolderRepository.save(folder);
    }

    // ===============================
    // Get User Folders
    // ===============================

    public List<MailFolder> getFolders(
            Integer userId
    ) {

        return mailFolderRepository.findByUserId(userId);

    }

    // ===============================
    // Rename Folder
    // ===============================

    public MailFolder renameFolder(
            Long folderId,
            String folderName
    ) {

        MailFolder folder = mailFolderRepository.findById(folderId)
                .orElseThrow(() -> new RuntimeException("Folder not found"));

        folder.setFolderName(folderName);

        return mailFolderRepository.save(folder);

    }

    // ===============================
    // Delete Folder
    // ===============================

    public void deleteFolder(
            Long folderId
    ) {

        MailFolder folder = mailFolderRepository.findById(folderId)
                .orElseThrow(() -> new RuntimeException("Folder not found"));

        mailFolderRepository.delete(folder);

    }

    // ===============================
    // Move Mail
    // ===============================

    public Mail moveMail(
            Long mailId,
            Long folderId
    ) {

        Mail mail = mailRepository.findById(mailId)
                .orElseThrow(() -> new RuntimeException("Mail not found"));

        MailFolder folder = mailFolderRepository.findById(folderId)
                .orElseThrow(() -> new RuntimeException("Folder not found"));

        mail.setFolder(folder);

        return mailRepository.save(mail);

    }

    // ===============================
    // Folder Mails
    // ===============================

    public List<Mail> getFolderMails(
            Long folderId
    ) {

        return mailRepository.findByFolderIdOrderBySentAtDesc(folderId);

    }

}