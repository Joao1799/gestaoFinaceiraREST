package com.joaodev.main.DTO.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@AllArgsConstructor
@Data
public class LoginUsuarioDTO {
    public String email;
    public String senha;
}
