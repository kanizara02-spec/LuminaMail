package com.Minimail.backend.service;

import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.entity.MailRule;
import com.Minimail.backend.repository.MailRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailRuleService {

    @Autowired
    private MailRuleRepository mailRuleRepository;

    // ===============================
    // Create Rule
    // ===============================

    public MailRule createRule(
            MailRule rule
    ) {

        return mailRuleRepository.save(rule);

    }

    // ===============================
    // Update Rule
    // ===============================

    public MailRule updateRule(
            Long id,
            MailRule updatedRule
    ) {

        MailRule rule =
                mailRuleRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Rule not found"));

        rule.setRuleName(updatedRule.getRuleName());
        rule.setSenderContains(updatedRule.getSenderContains());
        rule.setSubjectContains(updatedRule.getSubjectContains());
        rule.setMessageContains(updatedRule.getMessageContains());

        rule.setMarkImportant(updatedRule.isMarkImportant());
        rule.setMarkSpam(updatedRule.isMarkSpam());
        rule.setArchiveMail(updatedRule.isArchiveMail());
        rule.setStarMail(updatedRule.isStarMail());

        rule.setLabel(updatedRule.getLabel());
        rule.setCategory(updatedRule.getCategory());
        rule.setEnabled(updatedRule.isEnabled());

        return mailRuleRepository.save(rule);

    }

    // ===============================
    // Delete Rule
    // ===============================

    public void deleteRule(
            Long id
    ) {

        mailRuleRepository.deleteById(id);

    }

    // ===============================
    // Get Rules
    // ===============================

    public List<MailRule> getRules(
            String ownerEmail
    ) {

        return mailRuleRepository
                .findByOwnerEmailOrderByRuleNameAsc(ownerEmail);

    }

    // ===============================
    // Apply Rules
    // ===============================

    public void applyRules(
            Mail mail
    ) {

        List<MailRule> rules =
                mailRuleRepository.findByOwnerEmailAndEnabledTrue(
                        mail.getReceiverEmail()
                );

        for (MailRule rule : rules) {

            boolean matched = true;

            if (rule.getSenderContains() != null &&
                    !rule.getSenderContains().isBlank()) {

                matched &= mail.getSenderEmail()
                        .toLowerCase()
                        .contains(rule.getSenderContains().toLowerCase());

            }

            if (rule.getSubjectContains() != null &&
                    !rule.getSubjectContains().isBlank()) {

                matched &= mail.getSubject()
                        .toLowerCase()
                        .contains(rule.getSubjectContains().toLowerCase());

            }

            if (rule.getMessageContains() != null &&
                    !rule.getMessageContains().isBlank()) {

                matched &= mail.getMessage()
                        .toLowerCase()
                        .contains(rule.getMessageContains().toLowerCase());

            }

            if (!matched) {

                continue;

            }

            if (rule.isMarkImportant()) {

                mail.setImportant(true);

            }

            if (rule.isMarkSpam()) {

                mail.setSpam(true);

            }

            if (rule.isArchiveMail()) {

                mail.setArchived(true);

            }

            if (rule.isStarMail()) {

                mail.setStarred(true);

            }

            if (rule.getLabel() != null) {

                mail.setLabel(rule.getLabel());

            }

            if (rule.getCategory() != null) {

                mail.setCategory(rule.getCategory());

            }

        }

    }

}