package com.Minimail.backend.service;


import org.springframework.stereotype.Service;


@Service
public class AIEmailService {



    // ===============================
    // AI Email Writer
    // ===============================

    public String generateEmail(
            String topic,
            String receiverName,
            String tone
    ){

        return "Dear " + receiverName + ",\n\n"
                + "This is an AI generated email regarding "
                + topic
                + ".\n\n"
                + "Tone : "
                + tone
                + "\n\nRegards";

    }




    // ===============================
    // AI Reply Generator
    // ===============================

    public String generateReply(
            String originalMail
    ){

        return "Thank you for your email.\n\n"
                + "I have reviewed your message and will get back soon.\n\n"
                + "Regards";

    }




    // ===============================
    // AI Subject Generator
    // ===============================

    public String generateSubject(
            String content
    ){

        return "Regarding : "
                + content.substring(
                0,
                Math.min(
                        content.length(),
                        30
                )
        );

    }




    // ===============================
    // AI Grammar Fix
    // ===============================

    public String fixGrammar(
            String message
    ){

        return message
                .replace(
                        " i ",
                        " I "
                );

    }




    // ===============================
    // AI Tone Changer
    // ===============================

    public String changeTone(
            String message,
            String tone
    ){

        return "Tone changed to "
                + tone
                + ":\n\n"
                + message;

    }



}