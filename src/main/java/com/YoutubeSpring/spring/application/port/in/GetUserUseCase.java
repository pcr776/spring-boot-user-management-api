package com.YoutubeSpring.spring.application.port.in;

import com.YoutubeSpring.spring.domain.model.User;

import java.util.Optional;

public interface GetUserUseCase {
    Optional<User> findById(Long id);
}
