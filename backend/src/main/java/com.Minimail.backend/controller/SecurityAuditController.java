package com.Minimail.backend.controller;


import com.Minimail.backend.entity.SecurityAudit;
import com.Minimail.backend.service.SecurityAuditService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/security/audit")
@CrossOrigin(origins = "http://localhost:5173")
public class SecurityAuditController {



    @Autowired
    private SecurityAuditService service;





    @GetMapping
    public List<SecurityAudit> getAudits(
            Authentication authentication
    ){


        return service.getUserAudits(
                authentication.getName()
        );


    }



}