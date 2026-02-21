package br.com.fiap.fiap.dto.requests;

import lombok.Data;

@Data
public class RankingRequestDTO {
    private Long desafioId;
    private Long userId;
    private Integer pontos;
}
