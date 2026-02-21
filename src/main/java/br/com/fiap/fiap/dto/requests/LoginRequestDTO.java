package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String senha;
}
