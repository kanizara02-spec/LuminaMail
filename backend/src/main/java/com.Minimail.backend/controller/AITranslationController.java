package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AITranslation;
import com.Minimail.backend.service.AITranslationService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/translation")
@CrossOrigin(origins="http://localhost:5173")
public class AITranslationController {



    private final AITranslationService service;



    public AITranslationController(
            AITranslationService service
    ){

        this.service=service;

    }





    @PostMapping("/translate")
    public AITranslation translate(

            @RequestParam String text,

            @RequestParam String sourceLanguage,

            @RequestParam String targetLanguage,

            Authentication authentication

    ){


        return service.translate(
                authentication.getName(),
                text,
                sourceLanguage,
                targetLanguage
        );


    }





    @GetMapping("/history")
    public List<AITranslation> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );


    }


}