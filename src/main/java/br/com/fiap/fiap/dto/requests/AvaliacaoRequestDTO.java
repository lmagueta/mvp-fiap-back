package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class AvaliacaoRequestDTO {
    private Integer livroId;
    private String perguntas;
    private String respostas;
}
