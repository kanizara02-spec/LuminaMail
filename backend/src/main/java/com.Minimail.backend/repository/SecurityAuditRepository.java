package com.Minimail.backend.repository;


import com.Minimail.backend.entity.SecurityAudit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface SecurityAuditRepository
        extends JpaRepository<SecurityAudit,Long> {



    List<SecurityAudit> findByEmailOrderByCreatedAtDesc(
            String email
    );


}