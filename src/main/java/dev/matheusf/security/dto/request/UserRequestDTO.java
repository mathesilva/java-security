package dev.matheusf.security.dto.request;


import dev.matheusf.security.entity.User;

public record UserRequestDTO (Long id, String nome, String email){
    public UserRequestDTO(User user) {
        this(user.getId(), user.getName(), user.getEmail());
    }
}
