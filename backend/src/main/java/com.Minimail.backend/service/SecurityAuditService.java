package com.Minimail.backend.service;


import com.Minimail.backend.entity.SecurityAudit;
import com.Minimail.backend.repository.SecurityAuditRepository;

import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class SecurityAuditService {



    private final SecurityAuditRepository repository;



    public SecurityAuditService(
            SecurityAuditRepository repository
    ){

        this.repository = repository;

    }




    public SecurityAudit saveAudit(
            String email,
            String action,
            String description,
            String ipAddress
    ){


        SecurityAudit audit =
                new SecurityAudit();


        audit.setEmail(email);

        audit.setAction(action);

        audit.setDescription(description);

        audit.setIpAddress(ipAddress);



        return repository.save(audit);

    }





    public List<SecurityAudit> getUserAudits(
            String email
    ){

        return repository
                .findByEmailOrderByCreatedAtDesc(
                        email
                );

    }



}