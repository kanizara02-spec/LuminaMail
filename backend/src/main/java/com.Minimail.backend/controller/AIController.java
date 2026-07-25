package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AIAnalysis;
import com.Minimail.backend.service.AIService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:5173")
public class AIController {



    @Autowired
    private AIService aiService;




    // AI Mail Analysis

    @PostMapping("/analyze/{mailId}")
    public AIAnalysis analyzeMail(
            @PathVariable Long mailId,
            @RequestBody String message
    ){

        return aiService.analyzeMail(
                mailId,
                message
        );

    }





    // Get AI Result

    @GetMapping("/analysis/{mailId}")
    public AIAnalysis getAnalysis(
            @PathVariable Long mailId
    ){

        return aiService.getAnalysis(
                mailId
        );

    }



}