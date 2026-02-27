package com.YoutubeSpring.spring.infrastructure.persistance;

import com.YoutubeSpring.spring.application.port.out.UserRepositoryPort;
import com.YoutubeSpring.spring.domain.model.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepositoryAdapter implements UserRepositoryPort {

    private final SpringDataUserRepository springDataUserRepository;

    public JpaUserRepositoryAdapter(SpringDataUserRepository springDataUserRepository){
        this.springDataUserRepository = springDataUserRepository;
    }

    @Override
    public User save(User user){
        UserEntity userEntity = new UserEntity(user.id(), user.firstName(), user.lastName());
        final UserEntity savedUser = springDataUserRepository.save(userEntity);
        return new User(savedUser.id(), savedUser.firstName(), savedUser.lastName());
    }

    @Override
    public Optional<User> findById(Long id) {
        final UserEntity savedUser = springDataUserRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Not Found"));
        return Optional.of(new User(savedUser.id(), savedUser.firstName(), savedUser.lastName()));
    }
}
