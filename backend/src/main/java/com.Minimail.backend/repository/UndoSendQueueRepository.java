package com.Minimail.backend.repository;

import com.Minimail.backend.entity.UndoSendQueue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UndoSendQueueRepository extends JpaRepository<UndoSendQueue, Long> {

    Optional<UndoSendQueue> findByMailId(Long mailId);

}