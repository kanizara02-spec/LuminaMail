package com.Minimail.backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.Minimail.backend.entity.Email;

import java.util.List;


public interface EmailRepository extends JpaRepository<Email,Integer>{


    List<Email> findBySubjectContainingIgnoreCase(String keyword);


    List<Email> findBySenderIdAndDeleted(int senderId, boolean deleted);


}