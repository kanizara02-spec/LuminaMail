package com.Minimail.backend.controller;


import com.Minimail.backend.dto.UserResponse;
import com.Minimail.backend.entity.User;
import com.Minimail.backend.jwt.JwtUtil;
import com.Minimail.backend.repository.UserRepository;
import com.Minimail.backend.service.LoginHistoryService;
import com.Minimail.backend.service.UserService;


import jakarta.servlet.http.HttpServletRequest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {



    @Autowired
    private UserRepository userRepository;


    @Autowired
    private UserService userService;


    @Autowired
    private BCryptPasswordEncoder encoder;


    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private LoginHistoryService loginHistoryService;




    // ===============================
    // Register
    // ===============================

    @PostMapping("/register")
    public Object register(@RequestBody User user) {


        if(userRepository.findByEmail(user.getEmail()) != null){

            return "EMAIL ALREADY EXISTS";

        }


        user.setPassword(
                encoder.encode(user.getPassword())
        );


        user.setActive(true);


        return userService.registerUser(user);

    }




    // ===============================
    // Login
    // ===============================


    @PostMapping("/login")
    public Object login(
            @RequestBody User user,
            HttpServletRequest request
    ){


        User existing =
                userRepository.findByEmail(user.getEmail());



        if(existing == null){

            return "INVALID LOGIN";

        }



        boolean passwordMatch =
                encoder.matches(
                        user.getPassword(),
                        existing.getPassword()
                );



        if(passwordMatch){



            if(existing.isAccountLocked()){

                return "ACCOUNT LOCKED";

            }



            userService.loginUser(
                    existing.getEmail()
            );



            loginHistoryService.saveLoginHistory(
                    existing.getEmail(),
                    request.getRemoteAddr(),
                    request.getHeader("User-Agent"),
                    request.getHeader("User-Agent")
            );



            String token =
                    jwtUtil.generateToken(
                            existing.getEmail()
                    );



            return new LoginResponse(token);

        }



        return "INVALID LOGIN";

    }






    // ===============================
    // Profile
    // ===============================


    @GetMapping("/profile")
    public UserResponse profile(Authentication authentication){


        User user =
                userRepository.findByEmail(
                        authentication.getName()
                );



        return new UserResponse(

                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getProfileImage(),
                user.isActive(),
                user.isTwoFactorEnabled(),
                user.getRecoveryEmail(),
                user.isAccountLocked(),
                user.getLanguage(),
                user.isEmailNotification(),
                user.isSecurityNotification()

        );

    }





    // ===============================
    // Update Profile
    // ===============================


    @PutMapping("/profile/{id}")
    public User updateProfile(

            @PathVariable Integer id,

            @RequestParam String fullName,

            @RequestParam(required = false) String profileImage

    ){


        return userService.updateProfile(

                id,

                fullName,

                profileImage

        );

    }





    // ===============================
    // Password
    // ===============================


    @PutMapping("/password/{id}")
    public User updatePassword(

            @PathVariable Integer id,

            @RequestParam String password

    ){


        return userService.updatePassword(

                id,

                encoder.encode(password)

        );

    }





    // ===============================
    // Two Factor Authentication
    // ===============================


    @PutMapping("/2fa/enable/{id}")
    public User enableTwoFactor(

            @PathVariable Integer id,

            @RequestParam String otpSecret

    ){


        return userService.enableTwoFactor(
                id,
                otpSecret
        );

    }



    @PutMapping("/2fa/disable/{id}")
    public User disableTwoFactor(

            @PathVariable Integer id

    ){


        return userService.disableTwoFactor(id);

    }






    // ===============================
    // Recovery Email
    // ===============================


    @PutMapping("/recovery-email/{id}")
    public User updateRecoveryEmail(

            @PathVariable Integer id,

            @RequestParam String recoveryEmail

    ){


        return userService.updateRecoveryEmail(
                id,
                recoveryEmail
        );

    }







    // ===============================
    // Account Security
    // ===============================


    @PutMapping("/lock/{id}")
    public User lockAccount(

            @PathVariable Integer id

    ){


        return userService.lockAccount(id);

    }




    @PutMapping("/unlock/{id}")
    public User unlockAccount(

            @PathVariable Integer id

    ){


        return userService.unlockAccount(id);

    }








    // ===============================
    // Trusted Device
    // ===============================


    @PutMapping("/device/add/{id}")
    public User addTrustedDevice(

            @PathVariable Integer id,

            @RequestParam String deviceName,

            @RequestParam String ipAddress

    ){


        return userService.addTrustedDevice(
                id,
                deviceName,
                ipAddress
        );

    }




    @PutMapping("/device/remove/{id}")
    public User removeTrustedDevice(

            @PathVariable Integer id

    ){


        return userService.removeTrustedDevice(id);

    }








    // ===============================
    // Notification Settings
    // ===============================


    @PutMapping("/notifications/{id}")
    public User updateNotifications(

            @PathVariable Integer id,

            @RequestParam boolean emailNotification,

            @RequestParam boolean securityNotification

    ){


        return userService.updateNotificationSettings(
                id,
                emailNotification,
                securityNotification
        );

    }







    // ===============================
    // Get All Users
    // ===============================


    @GetMapping("/all")
    public List<User> getAllUsers(){


        return userRepository.findAll();

    }







    // ===============================
    // Login Response
    // ===============================


    public static class LoginResponse {


        private String token;



        public LoginResponse(String token){

            this.token = token;

        }



        public String getToken(){

            return token;

        }



        public void setToken(String token){

            this.token = token;

        }


    }


}