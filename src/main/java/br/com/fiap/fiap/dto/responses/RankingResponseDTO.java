package br.com.fiap.fiap.dto.responses;

import lombok.Data;

@Data
public class RankingResponseDTO {
    private Long rankingId;
    private UsuarioResponseDTO usuario;
    private DesafioResponseDTO desafio;
    private Integer pontos;
    private Integer posicao;
}
