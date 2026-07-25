package com.Minimail.backend.service;


import com.Minimail.backend.entity.AIReply;
import com.Minimail.backend.repository.AIReplyRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AIReplyService {


    private final AIReplyRepository repository;



    public AIReplyService(
            AIReplyRepository repository
    ){

        this.repository=repository;

    }





    public AIReply generateReply(
            String email,
            Long mailId,
            String receivedMessage,
            String tone
    ){


        AIReply reply =
                new AIReply();



        reply.setUserEmail(email);


        reply.setMailId(mailId);


        reply.setReceivedMessage(
                receivedMessage
        );


        reply.setReplyTone(tone);



        // Future AI model integration

        reply.setGeneratedReply(
                "AI generated reply with "
                        + tone
                        + " tone for the received email."
        );



        return repository.save(reply);

    }





    public List<AIReply> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }




    public List<AIReply> mailReplies(
            Long mailId
    ){

        return repository
                .findByMailIdOrderByCreatedAtDesc(mailId);

    }


}