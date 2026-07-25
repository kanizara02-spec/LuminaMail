package com.Minimail.backend.controller;


import org.springframework.web.bind.annotation.*;

import com.Minimail.backend.entity.Email;
import com.Minimail.backend.service.EmailService;


import java.util.List;


@RestController
@RequestMapping("/api/emails")
@CrossOrigin
public class EmailController {


    private final EmailService emailService;



    public EmailController(EmailService emailService){

        this.emailService=emailService;

    }




    @PostMapping("/send")
    public Email send(@RequestBody Email email){

        return emailService.sendEmail(email);

    }




    @GetMapping("/search/{keyword}")
    public List<Email> search(
            @PathVariable String keyword){

        return emailService.searchMail(keyword);

    }





    @PostMapping("/reply/{id}")
    public Email reply(
            @PathVariable int id,
            @RequestBody String message){

        return emailService.replyMail(id,message);

    }





    @PostMapping("/forward/{id}/{receiver}")
    public Email forward(
            @PathVariable int id,
            @PathVariable int receiver){

        return emailService.forwardMail(id,receiver);

    }





    @PutMapping("/attachment/{id}")
    public Email attachment(
            @PathVariable int id,
            @RequestBody String file){

        return emailService.uploadAttachment(id,file);

    }





    @GetMapping
    public List<Email> all(){

        return emailService.getAllEmails();

    }


}