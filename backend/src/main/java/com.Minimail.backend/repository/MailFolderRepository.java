package com.Minimail.backend.repository;

import com.Minimail.backend.entity.MailFolder;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MailFolderRepository
        extends JpaRepository<MailFolder, Long> {

    List<MailFolder> findByUserId(
            Integer userId
    );

    boolean existsByUserIdAndFolderNameIgnoreCase(
            Integer userId,
            String folderName
    );

}