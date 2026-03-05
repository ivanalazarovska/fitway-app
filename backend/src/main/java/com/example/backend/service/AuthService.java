package com.example.backend.service;

import com.example.backend.models.User;

import java.util.List;

public interface AuthService {
    User login(String username, String password);
    User register(String username, String password, String repeatPassword,
                  String name, String surname,String goal,String email);
    void logout(String username);

    List<User> findAll();

    void createAdminIfNotExists();

    User changePassword(String username, String oldPassword, String newPassword, String repeatNewPassword);

}