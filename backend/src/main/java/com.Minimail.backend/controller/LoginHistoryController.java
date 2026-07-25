package com.Minimail.backend.controller;


import com.Minimail.backend.entity.LoginHistory;
import com.Minimail.backend.service.LoginHistoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/security/login-history")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginHistoryController {



    @Autowired
    private LoginHistoryService loginHistoryService;





    // ===============================
    // Get Login History
    // ===============================

    @GetMapping
    public List<LoginHistory> getLoginHistory(
            Authentication authentication
    ){

        return loginHistoryService
                .getUserLoginHistory(
                        authentication.getName()
                );

    }





    // ===============================
    // Successful Login Count
    // ===============================

    @GetMapping("/count")
    public long getLoginCount(
            Authentication authentication
    ){

        return loginHistoryService
                .getSuccessfulLoginCount(
                        authentication.getName()
                );

    }



}