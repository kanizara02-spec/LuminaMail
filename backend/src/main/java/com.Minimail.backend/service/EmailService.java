package com.Minimail.backend.service;


import org.springframework.stereotype.Service;

import com.Minimail.backend.entity.Email;
import com.Minimail.backend.repository.EmailRepository;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class EmailService {


    private final EmailRepository emailRepository;



    public EmailService(EmailRepository emailRepository){

        this.emailRepository=emailRepository;

    }




    public Email sendEmail(Email email){

        email.setFolder("SENT");

        email.setDeleted(false);

        email.setSentAt(LocalDateTime.now());

        return emailRepository.save(email);

    }




// SEARCH MAIL

    public List<Email> searchMail(String keyword){

        return emailRepository.findBySubjectContainingIgnoreCase(keyword);

    }




// REPLY MAIL

    public Email replyMail(int id,String reply){


        Email old=emailRepository.findById(id).get();


        Email mail=new Email();


        mail.setSenderId(old.getReceiverId());

        mail.setReceiverId(old.getSenderId());

        mail.setSubject("RE:"+old.getSubject());

        mail.setMessage(reply);


        mail.setFolder("SENT");

        mail.setDeleted(false);

        mail.setSentAt(LocalDateTime.now());


        return emailRepository.save(mail);

    }





// FORWARD MAIL

    public Email forwardMail(int id,int receiver){


        Email old=emailRepository.findById(id).get();


        Email mail=new Email();


        mail.setSenderId(old.getSenderId());

        mail.setReceiverId(receiver);

        mail.setSubject("FWD:"+old.getSubject());

        mail.setMessage(old.getMessage());


        mail.setFolder("SENT");

        mail.setDeleted(false);

        mail.setSentAt(LocalDateTime.now());


        return emailRepository.save(mail);

    }





// Attachment

    public Email uploadAttachment(int id,String file){


        Email email=emailRepository.findById(id).get();


        email.setAttachment(file);


        return emailRepository.save(email);

    }



    public List<Email> getAllEmails(){

        return emailRepository.findAll();

    }


}