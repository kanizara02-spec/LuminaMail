package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AITone;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AIToneRepository
        extends JpaRepository<AITone,Long>{



    List<AITone>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );


}
