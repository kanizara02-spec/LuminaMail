package com.Minimail.backend.controller;


import com.Minimail.backend.service.AIEmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/ai/email")
@CrossOrigin(origins = "http://localhost:5173")
public class AIEmailController {



    @Autowired
    private AIEmailService aiEmailService;




    // ===============================
    // AI Email Writer
    // ===============================

    @PostMapping("/write")
    public String writeEmail(
            @RequestParam String topic,
            @RequestParam String receiverName,
            @RequestParam String tone
    ){

        return aiEmailService.generateEmail(
                topic,
                receiverName,
                tone
        );

    }





    // ===============================
    // AI Reply Generator
    // ===============================

    @PostMapping("/reply")
    public String generateReply(
            @RequestBody String mail
    ){

        return aiEmailService.generateReply(
                mail
        );

    }





    // ===============================
    // AI Subject Generator
    // ===============================

    @PostMapping("/subject")
    public String generateSubject(
            @RequestBody String content
    ){

        return aiEmailService.generateSubject(
                content
        );

    }





    // ===============================
    // AI Grammar Fix
    // ===============================

    @PostMapping("/grammar")
    public String grammarFix(
            @RequestBody String message
    ){

        return aiEmailService.fixGrammar(
                message
        );

    }





    // ===============================
    // AI Tone Change
    // ===============================

    @PostMapping("/tone")
    public String changeTone(
            @RequestParam String tone,
            @RequestBody String message
    ){

        return aiEmailService.changeTone(
                message,
                tone
        );

    }


}