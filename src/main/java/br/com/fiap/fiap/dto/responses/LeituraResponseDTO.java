package br.com.fiap.fiap.dto.responses;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LeituraResponseDTO {
    private Long leituraId;
    private UsuarioResponseDTO usuario;
    private LivroResponseDTO livro;
    private Integer progresso;
    private Integer notaAvaliacao;
    private Integer notaResenha;
    private LocalDateTime dtAtualizacao;
}
