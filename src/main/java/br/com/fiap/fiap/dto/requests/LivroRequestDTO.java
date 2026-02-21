package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class LivroRequestDTO {
    private String nome;
    private String descricao;
    private String foto;
    private String autor;
    private Integer anoPublicacao;
}
