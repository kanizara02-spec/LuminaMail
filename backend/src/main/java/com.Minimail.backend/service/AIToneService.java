package com.Minimail.backend.service;


import com.Minimail.backend.entity.AITone;
import com.Minimail.backend.repository.AIToneRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AIToneService {



    private final AIToneRepository repository;



    public AIToneService(
            AIToneRepository repository
    ){

        this.repository=repository;

    }





    public AITone changeTone(
            String email,
            String text,
            String tone
    ){


        AITone aiTone =
                new AITone();



        aiTone.setUserEmail(email);


        aiTone.setOriginalText(text);


        aiTone.setTone(tone);



        // Future AI Model Integration

        aiTone.setChangedText(
                "Converted message into "
                        + tone
                        + " tone : "
                        + text
        );



        return repository.save(aiTone);

    }





    public List<AITone> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }


}