package com.Minimail.backend.controller;

import com.Minimail.backend.entity.MailRule;
import com.Minimail.backend.service.MailRuleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mail-rules")
@CrossOrigin(origins = "http://localhost:5173")
public class MailRuleController {

    @Autowired
    private MailRuleService mailRuleService;

    @PostMapping
    public MailRule createRule(
            @RequestBody MailRule rule,
            Authentication authentication
    ) {

        rule.setOwnerEmail(authentication.getName());

        return mailRuleService.createRule(rule);

    }

    @PutMapping("/{id}")
    public MailRule updateRule(
            @PathVariable Long id,
            @RequestBody MailRule rule
    ) {

        return mailRuleService.updateRule(id, rule);

    }

    @DeleteMapping("/{id}")
    public void deleteRule(
            @PathVariable Long id
    ) {

        mailRuleService.deleteRule(id);

    }

    @GetMapping
    public List<MailRule> getRules(
            Authentication authentication
    ) {

        return mailRuleService.getRules(
                authentication.getName()
        );

    }

}