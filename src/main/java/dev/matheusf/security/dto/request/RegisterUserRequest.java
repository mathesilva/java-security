package dev.matheusf.security.dto.request;

import jakarta.validation.constraints.NotEmpty;
import org.apache.logging.log4j.util.Strings;

public record RegisterUserRequest(@NotEmpty(message = "nome é obrigatorio") String nome,
                                  @NotEmpty(message = "email é obrigatorio") String email,
                                  @NotEmpty(message = "senha é obrigatoria")String password){
}
