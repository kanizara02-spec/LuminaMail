package com.Minimail.backend.repository;


import com.Minimail.backend.entity.AIEmailWriter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface AIEmailWriterRepository
        extends JpaRepository<AIEmailWriter,Long>{



    List<AIEmailWriter>
    findByUserEmailOrderByCreatedAtDesc(
            String email
    );


}