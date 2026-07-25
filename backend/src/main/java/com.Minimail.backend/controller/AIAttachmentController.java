package com.Minimail.backend.controller;


import com.Minimail.backend.entity.AIAttachmentSummary;
import com.Minimail.backend.service.AIAttachmentService;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/ai/attachment")
@CrossOrigin(origins="http://localhost:5173")
public class AIAttachmentController {



    private final AIAttachmentService service;



    public AIAttachmentController(
            AIAttachmentService service
    ){

        this.service=service;

    }





    @PostMapping("/summary")
    public AIAttachmentSummary summarize(

            @RequestParam Long mailId,

            @RequestParam String fileName,

            @RequestParam String fileType,

            @RequestParam String content,

            Authentication authentication

    ){


        return service.summarize(
                authentication.getName(),
                mailId,
                fileName,
                fileType,
                content
        );


    }





    @GetMapping("/history")
    public List<AIAttachmentSummary> history(
            Authentication authentication
    ){


        return service.history(
                authentication.getName()
        );

    }





    @GetMapping("/mail/{mailId}")
    public List<AIAttachmentSummary> mailHistory(
            @PathVariable Long mailId
    ){


        return service.mailAttachmentHistory(
                mailId
        );

    }


}