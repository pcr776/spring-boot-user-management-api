package com.YoutubeSpring.spring.infrastructure.controller;

import com.YoutubeSpring.spring.application.port.in.CreateUserUseCase;
import com.YoutubeSpring.spring.application.port.in.GetUserUseCase;
import com.YoutubeSpring.spring.domain.model.User;
import com.YoutubeSpring.spring.infrastructure.controller.dto.UserRequest;
import com.YoutubeSpring.spring.infrastructure.controller.dto.UserResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase, GetUserUseCase getUserUseCase){
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
    }

    @PostMapping
    public UserResponse createUser(@RequestBody UserRequest userRequest){
        final User user = new User(null, userRequest.firsname(), userRequest.lastname());
        final User userCreated =  createUserUseCase.createUser(user);
        return new UserResponse(userCreated.id(), userCreated.firstName(), userCreated.lastName());
    }

    @PostMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id){
        final User user = getUserUseCase.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        return new UserResponse(user.id(), user.firstName(), user.lastName());
    }
}
