package br.com.fiap.fiap.dto.responses;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UsuarioResponseDTO {

    private Long usuarioId;
    private String nome;
    private String email;
    private Integer cargoId;
    private String disciplina;
    private String turma;
    private String foto;
    private String citacao;
    private String descricao;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;

}
