package com.Minimail.backend.service;


import com.Minimail.backend.entity.AISubject;
import com.Minimail.backend.repository.AISubjectRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AISubjectService {



    private final AISubjectRepository repository;



    public AISubjectService(
            AISubjectRepository repository
    ){

        this.repository=repository;

    }





    public AISubject generateSubject(
            String email,
            String content,
            String category
    ){


        AISubject subject =
                new AISubject();



        subject.setUserEmail(email);


        subject.setEmailContent(content);


        subject.setCategory(category);



        // Future AI integration

        subject.setGeneratedSubject(
                "AI Generated Subject for "
                        + category
        );



        return repository.save(subject);

    }





    public List<AISubject> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }


}