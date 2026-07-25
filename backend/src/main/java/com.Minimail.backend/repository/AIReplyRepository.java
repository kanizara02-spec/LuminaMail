package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AIReply;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AIReplyRepository
        extends JpaRepository<AIReply,Long>{



    List<AIReply>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );



    List<AIReply>
    findByMailIdOrderByCreatedAtDesc(
            Long mailId
    );


}