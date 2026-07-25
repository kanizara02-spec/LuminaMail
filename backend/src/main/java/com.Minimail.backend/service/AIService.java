package com.Minimail.backend.service;


import com.Minimail.backend.entity.AIAnalysis;
import com.Minimail.backend.repository.AIAnalysisRepository;

import org.springframework.stereotype.Service;



@Service
public class AIService {



    private final AIAnalysisRepository aiRepository;



    public AIService(
            AIAnalysisRepository aiRepository
    ){

        this.aiRepository = aiRepository;

    }




    public AIAnalysis analyzeMail(
            Long mailId,
            String message
    ){


        AIAnalysis analysis =
                new AIAnalysis();


        analysis.setMailId(mailId);



        analysis.setSummary(
                "AI summary will be generated here"
        );


        analysis.setPriorityScore(
                0.5
        );


        analysis.setSpamScore(
                0.1
        );


        analysis.setPhishingScore(
                0.1
        );


        analysis.setDetectedTone(
                "Neutral"
        );


        analysis.setDetectedLanguage(
                "English"
        );



        return aiRepository.save(
                analysis
        );

    }




    public AIAnalysis getAnalysis(
            Long mailId
    ){

        return aiRepository
                .findByMailId(mailId)
                .orElse(null);

    }



}