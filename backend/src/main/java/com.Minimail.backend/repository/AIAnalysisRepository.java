package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AIAnalysis;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;



public interface AIAnalysisRepository
        extends JpaRepository<AIAnalysis, Long> {



    Optional<AIAnalysis> findByMailId(Long mailId);



}