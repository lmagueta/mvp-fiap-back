package br.com.fiap.fiap.dto.responses;

import lombok.Data;

@Data
public class ResenhaResponseDTO {
    private Long resenhaId;
    private Long leituraId;
    private String titulo;
    private String resenha;
}
