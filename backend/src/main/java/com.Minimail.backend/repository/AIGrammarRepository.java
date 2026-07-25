package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AIGrammar;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AIGrammarRepository
        extends JpaRepository<AIGrammar,Long>{



    List<AIGrammar>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );


}