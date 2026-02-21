package br.com.fiap.fiap.dto.responses;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DesafioResponseDTO {
    private Long desafioId;
    private String nome;
    private String descricao;
    private LocalDate dtInicio;
    private LocalDate dtFim;
    private Integer usuarioId;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
}
