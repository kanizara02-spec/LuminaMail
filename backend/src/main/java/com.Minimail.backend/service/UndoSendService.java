package com.Minimail.backend.service;

import com.Minimail.backend.entity.Mail;
import com.Minimail.backend.entity.UndoSendQueue;
import com.Minimail.backend.repository.MailRepository;
import com.Minimail.backend.repository.UndoSendQueueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UndoSendService {

    @Autowired
    private UndoSendQueueRepository undoSendQueueRepository;

    @Autowired
    private MailRepository mailRepository;

    public void queueMail(Mail mail) {

        UndoSendQueue queue = new UndoSendQueue();

        queue.setMailId(mail.getId());

        queue.setCancelled(false);

        queue.setExpiryTime(
                LocalDateTime.now().plusSeconds(30)
        );

        undoSendQueueRepository.save(queue);

    }

    public boolean undoSend(Long mailId) {

        UndoSendQueue queue =
                undoSendQueueRepository
                        .findByMailId(mailId)
                        .orElse(null);

        if (queue == null) {
            return false;
        }

        if (queue.isCancelled()) {
            return false;
        }

        if (LocalDateTime.now().isAfter(queue.getExpiryTime())) {
            return false;
        }

        Mail mail =
                mailRepository.findById(mailId)
                        .orElse(null);

        if (mail == null) {
            return false;
        }

        mailRepository.delete(mail);

        queue.setCancelled(true);

        undoSendQueueRepository.save(queue);

        return true;
    }

}