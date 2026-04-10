package dev.matheusf.security.service;

import dev.matheusf.security.dto.response.UserResponseDTO;
import dev.matheusf.security.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> listarAll() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDTO::new)
                .toList();
    }

    public UserResponseDTO buscarID(Long id) {
        var buscaPorID = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));
        return new UserResponseDTO(buscaPorID);
    }

    public void deletar(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Usuario nao encontrado");
        }
         userRepository.deleteById(id);
    }
}