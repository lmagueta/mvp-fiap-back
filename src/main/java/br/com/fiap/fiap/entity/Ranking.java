package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarioDesafio")
@Data
public class Ranking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuarioDesafioId")
    private Long rankingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuarioId", insertable = false, updatable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "desafioId", insertable = false, updatable = false)
    private Desafio desafio;

    @Column(name = "usuarioId", nullable = false)
    private Integer usuarioId;

    @Column(name = "desafioId", nullable = false)
    private Integer desafioId;

    @Column(name = "pontos", nullable = false)
    private Integer pontos;

}
