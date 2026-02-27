package com.YoutubeSpring.spring.application.port.out;

import com.YoutubeSpring.spring.domain.model.User;

import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> findById(Long id);
}
