package com.Minimail.backend.service;

import com.Minimail.backend.entity.MailTemplate;
import com.Minimail.backend.repository.MailTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailTemplateService {

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    // ===============================
    // Create Template
    // ===============================

    public MailTemplate createTemplate(
            MailTemplate template
    ) {

        return mailTemplateRepository.save(template);

    }

    // ===============================
    // Update Template
    // ===============================

    public MailTemplate updateTemplate(
            Long id,
            MailTemplate updatedTemplate
    ) {

        MailTemplate template =
                mailTemplateRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Template not found"));

        template.setTemplateName(
                updatedTemplate.getTemplateName()
        );

        template.setSubject(
                updatedTemplate.getSubject()
        );

        template.setMessage(
                updatedTemplate.getMessage()
        );

        template.setFavorite(
                updatedTemplate.isFavorite()
        );

        return mailTemplateRepository.save(template);

    }

    // ===============================
    // Delete Template
    // ===============================

    public void deleteTemplate(
            Long id
    ) {

        mailTemplateRepository.deleteById(id);

    }

    // ===============================
    // Get Template
    // ===============================

    public MailTemplate getTemplate(
            Long id
    ) {

        return mailTemplateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Template not found"));

    }

    // ===============================
    // Get User Templates
    // ===============================

    public List<MailTemplate> getTemplates(
            String ownerEmail
    ) {

        return mailTemplateRepository
                .findByOwnerEmailOrderByTemplateNameAsc(
                        ownerEmail
                );

    }

    // ===============================
    // Favorite / Unfavorite
    // ===============================

    public MailTemplate toggleFavorite(
            Long id
    ) {

        MailTemplate template =
                getTemplate(id);

        template.setFavorite(
                !template.isFavorite()
        );

        return mailTemplateRepository.save(template);

    }

}