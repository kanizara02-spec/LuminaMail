package com.Minimail.backend.service;


import com.Minimail.backend.entity.AIGrammar;
import com.Minimail.backend.repository.AIGrammarRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AIGrammarService {



    private final AIGrammarRepository repository;



    public AIGrammarService(
            AIGrammarRepository repository
    ){

        this.repository=repository;

    }





    public AIGrammar fixGrammar(
            String email,
            String text,
            String language
    ){


        AIGrammar grammar =
                new AIGrammar();



        grammar.setUserEmail(email);


        grammar.setOriginalText(text);


        grammar.setLanguage(language);



        // Future AI model integration

        grammar.setCorrectedText(
                "Corrected grammar version of: "
                        + text
        );



        return repository.save(grammar);


    }





    public List<AIGrammar> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }


}