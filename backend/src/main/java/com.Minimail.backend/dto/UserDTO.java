package com.Minimail.backend.dto;


public class UserDTO {


    private int id;

    private String fullName;

    private String email;

    private String profileImage;

    private boolean active;



    public UserDTO(
            int id,
            String fullName,
            String email,
            String profileImage,
            boolean active
    ){

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.profileImage = profileImage;
        this.active = active;

    }



    public int getId() {
        return id;
    }


    public String getFullName() {
        return fullName;
    }


    public String getEmail() {
        return email;
    }


    public String getProfileImage() {
        return profileImage;
    }


    public boolean isActive() {
        return active;
    }

}