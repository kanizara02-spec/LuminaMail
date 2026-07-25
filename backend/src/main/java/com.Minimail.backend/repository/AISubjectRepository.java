package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AISubject;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AISubjectRepository
        extends JpaRepository<AISubject,Long>{



    List<AISubject>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );


}