package com.Minimail.backend.service;


import com.Minimail.backend.entity.AITranslation;
import com.Minimail.backend.repository.AITranslationRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AITranslationService {



    private final AITranslationRepository repository;



    public AITranslationService(
            AITranslationRepository repository
    ){

        this.repository=repository;

    }





    public AITranslation translate(

            String email,

            String text,

            String sourceLanguage,

            String targetLanguage

    ){


        AITranslation translation =
                new AITranslation();



        translation.setUserEmail(email);


        translation.setOriginalText(text);


        translation.setSourceLanguage(
                sourceLanguage
        );


        translation.setTargetLanguage(
                targetLanguage
        );



        // Future AI translation model integration

        translation.setTranslatedText(
                "Translated text from "
                        + sourceLanguage
                        + " to "
                        + targetLanguage
        );



        return repository.save(translation);


    }





    public List<AITranslation> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }



}