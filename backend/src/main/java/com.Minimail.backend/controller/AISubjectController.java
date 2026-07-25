package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AISubject;
import com.Minimail.backend.service.AISubjectService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/subject")
@CrossOrigin(origins="http://localhost:5173")
public class AISubjectController {



    private final AISubjectService service;



    public AISubjectController(
            AISubjectService service
    ){

        this.service=service;

    }





    @PostMapping("/generate")
    public AISubject generate(

            @RequestParam String content,

            @RequestParam String category,

            Authentication authentication

    ){


        return service.generateSubject(
                authentication.getName(),
                content,
                category
        );

    }





    @GetMapping("/history")
    public List<AISubject> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );

    }


}