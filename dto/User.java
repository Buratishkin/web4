package org.example.web4.back.dto;

import org.example.web4.back.entity.UserEntity;

public class User {
    private String username;
    private String password;
    private String profilePhoto;
    public User(){}
    public User(String username, String password, String profilePhoto) {
        this.username = username;
        this.password = password;
        this.profilePhoto = profilePhoto;
    }

    public User(UserEntity user) {
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.profilePhoto =  user.getProfilePhoto();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProfilePhoto() {
        return profilePhoto;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
