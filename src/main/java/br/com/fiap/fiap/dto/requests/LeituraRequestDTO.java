package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class LeituraRequestDTO {
    private Long livroId;
    private Integer progresso;
}
