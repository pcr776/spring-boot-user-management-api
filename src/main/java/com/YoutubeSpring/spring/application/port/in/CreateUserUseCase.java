package com.YoutubeSpring.spring.application.port.in;

import com.YoutubeSpring.spring.domain.model.User;

public interface CreateUserUseCase {
    User createUser(User user);
}
