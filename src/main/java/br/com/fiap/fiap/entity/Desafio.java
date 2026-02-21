package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "desafio")
@Data
public class Desafio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "desafioId")
    private Long desafioId;

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Lob
    @Column(name = "descricao")
    private String descricao;

    @Column(name = "dtInicio", nullable = false)
    private LocalDate dtInicio;

    @Column(name = "dtFim", nullable = false)
    private LocalDate dtFim;

    @Column(name = "dtCriacao")
    private LocalDateTime dtCriacao;

    @Column(name = "dtAtualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "usuarioId", nullable = false)
    private Integer usuarioId;
}
