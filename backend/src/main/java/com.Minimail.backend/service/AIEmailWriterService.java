package com.Minimail.backend.service;


import com.Minimail.backend.entity.AIEmailWriter;
import com.Minimail.backend.repository.AIEmailWriterRepository;

import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AIEmailWriterService {


    private final AIEmailWriterRepository repository;



    public AIEmailWriterService(
            AIEmailWriterRepository repository
    ){

        this.repository = repository;

    }




    public AIEmailWriter generateEmail(
            String email,
            String purpose,
            String input,
            String tone
    ){


        AIEmailWriter writer =
                new AIEmailWriter();


        writer.setUserEmail(email);

        writer.setPurpose(purpose);

        writer.setInputText(input);

        writer.setTone(tone);



        // Future OpenAI API integration place

        writer.setGeneratedEmail(
                "Generated professional email based on "
                        + purpose
                        + " with "
                        + tone
                        + " tone."
        );



        return repository.save(writer);

    }





    public List<AIEmailWriter> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }



}