package com.YoutubeSpring.spring.domain.service;

import com.YoutubeSpring.spring.domain.model.User;

public class UserValidationService {

    public static boolean validateUser(User user){
        return user.firstName() != null && user.lastName() != null;
    }
}
