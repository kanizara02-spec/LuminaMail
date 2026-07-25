package com.Minimail.backend.service;


import com.Minimail.backend.entity.AIAttachmentSummary;
import com.Minimail.backend.repository.AIAttachmentRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class AIAttachmentService {



    private final AIAttachmentRepository repository;



    public AIAttachmentService(
            AIAttachmentRepository repository
    ){

        this.repository=repository;

    }





    public AIAttachmentSummary summarize(

            String email,

            Long mailId,

            String fileName,

            String fileType,

            String content

    ){


        AIAttachmentSummary summary =
                new AIAttachmentSummary();



        summary.setUserEmail(email);


        summary.setMailId(mailId);


        summary.setFileName(fileName);


        summary.setFileType(fileType);


        summary.setExtractedText(content);



        // Future PDF/Word parser + AI integration

        summary.setSummary(
                "AI generated summary for attachment : "
                        + fileName
        );



        return repository.save(summary);


    }





    public List<AIAttachmentSummary> history(
            String email
    ){

        return repository
                .findByUserEmailOrderByCreatedAtDesc(email);

    }





    public List<AIAttachmentSummary> mailAttachmentHistory(
            Long mailId
    ){

        return repository
                .findByMailIdOrderByCreatedAtDesc(mailId);

    }


}