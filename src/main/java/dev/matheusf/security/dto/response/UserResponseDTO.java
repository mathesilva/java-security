package dev.matheusf.security.dto.response;

import dev.matheusf.security.entity.User;

public record UserResponseDTO(Long id, String nome, String email) {
    public UserResponseDTO(User user){
        this(user.getId(), user.getName(), user.getEmail());
    }
}
