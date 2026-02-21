package br.com.fiap.fiap.dto.responses;

import lombok.Data;

@Data
public class AvaliacaoResponseDTO {
    private Long avaliacaoId;
    private Integer livroId;
    private String perguntas;
    private String respostas;
}
