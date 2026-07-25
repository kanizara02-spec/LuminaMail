package com.Minimail.backend.controller;


import com.Minimail.backend.service.AIDocumentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/ai/document")
@CrossOrigin(origins = "http://localhost:5173")
public class AIDocumentController {



    @Autowired
    private AIDocumentService aiDocumentService;





    // ===============================
    // AI Summarizer
    // ===============================

    @PostMapping("/summarize")
    public String summarize(
            @RequestBody String message
    ){

        return aiDocumentService.summarizeMail(
                message
        );

    }






    // ===============================
    // AI Translation
    // ===============================

    @PostMapping("/translate")
    public String translate(
            @RequestParam String language,
            @RequestBody String message
    ){

        return aiDocumentService.translate(
                message,
                language
        );

    }







    // ===============================
    // AI Attachment Summary
    // ===============================

    @PostMapping("/attachment-summary")
    public String attachmentSummary(
            @RequestParam String fileName,
            @RequestBody String content
    ){

        return aiDocumentService.summarizeAttachment(
                fileName,
                content
        );

    }







    // ===============================
    // AI Meeting Extractor
    // ===============================

    @PostMapping("/meeting")
    public String extractMeeting(
            @RequestBody String message
    ){

        return aiDocumentService.extractMeetingDetails(
                message
        );

    }



}