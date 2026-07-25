package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AIEmailWriter;
import com.Minimail.backend.service.AIEmailWriterService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/writer")
@CrossOrigin(origins="http://localhost:5173")
public class AIEmailWriterController {



    private final AIEmailWriterService service;



    public AIEmailWriterController(
            AIEmailWriterService service
    ){

        this.service = service;

    }





    @PostMapping("/generate")
    public AIEmailWriter generate(
            @RequestParam String purpose,
            @RequestParam String input,
            @RequestParam String tone,
            Authentication authentication
    ){


        return service.generateEmail(
                authentication.getName(),
                purpose,
                input,
                tone
        );


    }





    @GetMapping("/history")
    public List<AIEmailWriter> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );


    }


}