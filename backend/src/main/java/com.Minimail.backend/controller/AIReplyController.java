package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AIReply;
import com.Minimail.backend.service.AIReplyService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/reply")
@CrossOrigin(origins="http://localhost:5173")
public class AIReplyController {



    private final AIReplyService service;



    public AIReplyController(
            AIReplyService service
    ){

        this.service=service;

    }





    @PostMapping("/generate")
    public AIReply generateReply(

            @RequestParam Long mailId,

            @RequestParam String message,

            @RequestParam String tone,

            Authentication authentication

    ){


        return service.generateReply(
                authentication.getName(),
                mailId,
                message,
                tone
        );


    }





    @GetMapping("/history")
    public List<AIReply> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );

    }





    @GetMapping("/mail/{mailId}")
    public List<AIReply> mailReplies(
            @PathVariable Long mailId
    ){

        return service.mailReplies(mailId);

    }


}