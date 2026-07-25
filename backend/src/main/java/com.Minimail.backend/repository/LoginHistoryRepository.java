package com.Minimail.backend.repository;

import com.Minimail.backend.entity.LoginHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long> {


    List<LoginHistory> findByEmailOrderByLoginTimeDesc(
            String email
    );


    List<LoginHistory> findByEmailAndSuccessfulTrueOrderByLoginTimeDesc(
            String email
    );


    long countByEmailAndSuccessfulTrue(
            String email
    );


}