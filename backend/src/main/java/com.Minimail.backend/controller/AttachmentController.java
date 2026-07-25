package com.Minimail.backend.controller;


import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.service.AttachmentSecurityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/attachment")
@CrossOrigin(origins = "http://localhost:5173")
public class AttachmentController {



    @Autowired
    private AttachmentSecurityService attachmentSecurityService;




    // Scan Attachment

    @PostMapping("/scan/{mailId}")
    public Mail scanAttachment(
            @PathVariable Long mailId
    ){

        return attachmentSecurityService
                .scanAttachment(mailId);

    }






    // Get Attachment Status

    @GetMapping("/status/{mailId}")
    public String getAttachmentStatus(
            @PathVariable Long mailId
    ){

        return attachmentSecurityService
                .getAttachmentStatus(mailId);

    }


}