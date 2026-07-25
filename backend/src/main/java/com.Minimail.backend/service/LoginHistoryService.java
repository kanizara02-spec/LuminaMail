package com.Minimail.backend.service;


import com.Minimail.backend.entity.LoginHistory;
import com.Minimail.backend.repository.LoginHistoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;



@Service
public class LoginHistoryService {



    @Autowired
    private LoginHistoryRepository loginHistoryRepository;




    public LoginHistory saveLoginHistory(
            String email,
            String ipAddress,
            String deviceName,
            String browser
    ){


        LoginHistory history = new LoginHistory();


        history.setEmail(email);

        history.setIpAddress(ipAddress);

        history.setDeviceName(deviceName);

        history.setBrowser(browser);

        history.setSuccessful(true);

        history.setLoginTime(
                LocalDateTime.now()
        );


        return loginHistoryRepository.save(history);

    }





    public List<LoginHistory> getUserLoginHistory(
            String email
    ){

        return loginHistoryRepository
                .findByEmailOrderByLoginTimeDesc(email);

    }





    public long getSuccessfulLoginCount(
            String email
    ){

        return loginHistoryRepository
                .countByEmailAndSuccessfulTrue(email);

    }


}