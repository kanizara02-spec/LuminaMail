package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AITranslation;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AITranslationRepository
        extends JpaRepository<AITranslation,Long>{



    List<AITranslation>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );


}