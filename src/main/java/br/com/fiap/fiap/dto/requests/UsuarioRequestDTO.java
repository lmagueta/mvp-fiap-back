package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class UsuarioRequestDTO {

    private String nome;
    private String email;
    private String senha;
    private Integer cargoId;
    private String disciplina;
    private String turma;
    private String foto;
    private String citacao;
    private String descricao;

}
