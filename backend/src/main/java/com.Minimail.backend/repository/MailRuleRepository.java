package com.Minimail.backend.repository;

import com.Minimail.backend.entity.MailRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MailRuleRepository extends JpaRepository<MailRule, Long> {

    List<MailRule> findByOwnerEmailAndEnabledTrue(
            String ownerEmail
    );

    List<MailRule> findByOwnerEmailOrderByRuleNameAsc(
            String ownerEmail
    );

}