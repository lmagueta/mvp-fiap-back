package br.com.fiap.fiap.dto.requests;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DesafioRequestDTO {
    private String nome;
    private String descricao;
    private LocalDate dtInicio;
    private LocalDate dtFim;
}
