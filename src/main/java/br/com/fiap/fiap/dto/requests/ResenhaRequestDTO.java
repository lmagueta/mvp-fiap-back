package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class ResenhaRequestDTO {
    private Long leituraId;
    private String titulo;
    private String resenha;
}
