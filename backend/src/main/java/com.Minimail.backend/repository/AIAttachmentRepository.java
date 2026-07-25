package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AIAttachmentSummary;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AIAttachmentRepository
        extends JpaRepository<AIAttachmentSummary,Long>{



    List<AIAttachmentSummary>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );



    List<AIAttachmentSummary>
    findByMailIdOrderByCreatedAtDesc(
            Long mailId
    );


}