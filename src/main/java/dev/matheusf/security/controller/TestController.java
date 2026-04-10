package dev.matheusf.security.controller;

import dev.matheusf.security.dto.response.UserResponseDTO;
import dev.matheusf.security.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listar")
public class TestController {

    private final UserService userService;

    public TestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>>listar(){
        return ResponseEntity.ok(userService.listarAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(userService.buscarID(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUser(@PathVariable Long id){
         userService.deletar(id);
         return ResponseEntity.noContent().build();
    }
}
