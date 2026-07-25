package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AITone;
import com.Minimail.backend.service.AIToneService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/tone")
@CrossOrigin(origins="http://localhost:5173")
public class AIToneController {



    private final AIToneService service;



    public AIToneController(
            AIToneService service
    ){

        this.service=service;

    }





    @PostMapping("/change")
    public AITone changeTone(

            @RequestParam String text,

            @RequestParam String tone,

            Authentication authentication

    ){


        return service.changeTone(
                authentication.getName(),
                text,
                tone
        );


    }





    @GetMapping("/history")
    public List<AITone> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );

    }


}