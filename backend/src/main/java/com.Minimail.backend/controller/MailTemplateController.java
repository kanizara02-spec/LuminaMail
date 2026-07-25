package com.Minimail.backend.controller;

import com.Minimail.backend.entity.MailTemplate;
import com.Minimail.backend.service.MailTemplateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/templates")
@CrossOrigin(origins = "http://localhost:5173")
public class MailTemplateController {

    @Autowired
    private MailTemplateService mailTemplateService;

    // ===============================
    // Create Template
    // ===============================

    @PostMapping
    public MailTemplate createTemplate(
            @RequestBody MailTemplate template,
            Authentication authentication
    ) {

        template.setOwnerEmail(
                authentication.getName()
        );

        return mailTemplateService.createTemplate(
                template
        );

    }

    // ===============================
    // Update Template
    // ===============================

    @PutMapping("/{id}")
    public MailTemplate updateTemplate(
            @PathVariable Long id,
            @RequestBody MailTemplate template
    ) {

        return mailTemplateService.updateTemplate(
                id,
                template
        );

    }

    // ===============================
    // Delete Template
    // ===============================

    @DeleteMapping("/{id}")
    public void deleteTemplate(
            @PathVariable Long id
    ) {

        mailTemplateService.deleteTemplate(id);

    }

    // ===============================
    // Get Single Template
    // ===============================

    @GetMapping("/{id}")
    public MailTemplate getTemplate(
            @PathVariable Long id
    ) {

        return mailTemplateService.getTemplate(id);

    }

    // ===============================
    // Get My Templates
    // ===============================

    @GetMapping
    public List<MailTemplate> getMyTemplates(
            Authentication authentication
    ) {

        return mailTemplateService.getTemplates(
                authentication.getName()
        );

    }

    // ===============================
    // Favorite / Unfavorite
    // ===============================

    @PutMapping("/favorite/{id}")
    public MailTemplate toggleFavorite(
            @PathVariable Long id
    ) {

        return mailTemplateService.toggleFavorite(id);

    }

}