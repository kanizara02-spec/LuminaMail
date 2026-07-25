package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AIGrammar;
import com.Minimail.backend.service.AIGrammarService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/grammar")
@CrossOrigin(origins="http://localhost:5173")
public class AIGrammarController {



    private final AIGrammarService service;



    public AIGrammarController(
            AIGrammarService service
    ){

        this.service=service;

    }





    @PostMapping("/fix")
    public AIGrammar fixGrammar(

            @RequestParam String text,

            @RequestParam String language,

            Authentication authentication

    ){


        return service.fixGrammar(
                authentication.getName(),
                text,
                language
        );


    }





    @GetMapping("/history")
    public List<AIGrammar> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );


    }


}