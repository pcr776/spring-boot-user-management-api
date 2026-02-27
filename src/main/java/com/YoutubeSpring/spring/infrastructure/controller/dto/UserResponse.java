package com.YoutubeSpring.spring.infrastructure.controller.dto;

public record UserResponse(
        Long id,
        String firsname,
        String lastname
) {
}