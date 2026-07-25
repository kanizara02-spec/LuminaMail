package com.Minimail.backend.controller;

import com.Minimail.backend.entity.User;
import com.Minimail.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:5173")
public class ProfileController {


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private BCryptPasswordEncoder encoder;





    // GET PROFILE

    @GetMapping
    public User getProfile(
            Authentication authentication
    ) {


        return userRepository.findByEmail(
                authentication.getName()
        );


    }








    // UPDATE PROFILE NAME

    @PutMapping("/update")
    public User updateProfile(

            @RequestParam("fullName") String fullName,

            Authentication authentication

    ) {


        User user =
                userRepository.findByEmail(
                        authentication.getName()
                );



        user.setFullName(
                fullName
        );



        return userRepository.save(user);


    }









    // UPLOAD PROFILE IMAGE

    @PutMapping("/image")
    public User uploadProfileImage(

            @RequestParam("file") MultipartFile file,

            Authentication authentication

    ) throws IOException {



        User user =
                userRepository.findByEmail(
                        authentication.getName()
                );



        if(file != null && !file.isEmpty()){



            String uploadFolder =
                    "uploads/profile/";



            Files.createDirectories(
                    Paths.get(uploadFolder)
            );



            String filePath =
                    uploadFolder +
                            file.getOriginalFilename();




            Files.write(

                    Paths.get(filePath),

                    file.getBytes()

            );



            user.setProfileImage(
                    filePath
            );


        }




        return userRepository.save(user);


    }









    // CHANGE PASSWORD

    @PutMapping("/password")
    public String changePassword(

            @RequestParam("oldPassword") String oldPassword,

            @RequestParam("newPassword") String newPassword,

            Authentication authentication

    ) {



        User user =
                userRepository.findByEmail(
                        authentication.getName()
                );





        if(user == null){

            return "USER NOT FOUND";

        }






        if(!encoder.matches(

                oldPassword,

                user.getPassword()

        )){


            return "OLD PASSWORD WRONG";


        }







        if(!isValidPassword(newPassword)){


            return "PASSWORD RULES NOT MATCHED";


        }








        user.setPassword(

                encoder.encode(

                        newPassword

                )

        );



        userRepository.save(user);




        return "PASSWORD UPDATED";


    }









    // PASSWORD VALIDATION

    private boolean isValidPassword(String password){


        String pattern =

                "^(?=.*[a-z])" +

                        "(?=.*[A-Z])" +

                        "(?=.*\\d)" +

                        "(?=.*[@$!%*?&#])" +

                        "[A-Za-z\\d@$!%*?&#]{8,}$";



        return password.matches(pattern);


    }





}