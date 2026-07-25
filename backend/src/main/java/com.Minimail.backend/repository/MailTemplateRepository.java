package com.Minimail.backend.repository;

import com.Minimail.backend.entity.MailTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MailTemplateRepository extends JpaRepository<MailTemplate, Long> {

    List<MailTemplate> findByOwnerEmailOrderByTemplateNameAsc(
            String ownerEmail
    );

}