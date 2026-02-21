package br.com.fiap.fiap.dto.responses;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LivroResponseDTO {
    private Long livroId;
    private String nome;
    private String descricao;
    private String foto;
    private String autor;
    private Integer anoPublicacao;
    private Integer usuarioId;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
}
