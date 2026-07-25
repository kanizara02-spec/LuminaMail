package com.Minimail.backend.service;


import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.repository.MailRepository;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;



@Service
public class AttachmentSecurityService {



    private final MailRepository mailRepository;



    public AttachmentSecurityService(
            MailRepository mailRepository
    ){

        this.mailRepository = mailRepository;

    }




    public Mail scanAttachment(Long mailId){


        Mail mail =
                mailRepository.findById(mailId)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );



        String attachment =
                mail.getAttachmentName();



        if(attachment == null || attachment.isEmpty()){


            mail.setVirusScanned(true);

            mail.setVirusStatus("NO_ATTACHMENT");


            return mailRepository.save(mail);

        }




        boolean suspicious =
                checkFileType(attachment);



        if(suspicious){


            mail.setVirusStatus(
                    "SUSPICIOUS_FILE"
            );


        }
        else{


            mail.setVirusStatus(
                    "SAFE"
            );


        }



        mail.setVirusScanned(true);



        return mailRepository.save(mail);

    }






    private boolean checkFileType(
            String fileName
    ){


        List<String> dangerousExtensions =
                Arrays.asList(
                        ".exe",
                        ".bat",
                        ".cmd",
                        ".scr",
                        ".js",
                        ".vbs"
                );



        String lower =
                fileName.toLowerCase();



        for(String extension : dangerousExtensions){


            if(lower.endsWith(extension)){

                return true;

            }

        }



        return false;

    }




    public String getAttachmentStatus(
            Long mailId
    ){


        Mail mail =
                mailRepository.findById(mailId)
                        .orElseThrow(
                                () -> new RuntimeException("Mail not found")
                        );


        return mail.getVirusStatus();

    }


}