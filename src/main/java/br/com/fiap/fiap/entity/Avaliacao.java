package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "avaliacao")
@Data
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "avaliacaoId")
    private Long avaliacaoId;

    @Column(name = "livroId", nullable = false)
    private Integer livroId;

    @Lob
    @Column(name = "perguntas", nullable = false)
    private String perguntas;

    @Lob
    @Column(name = "respostas", nullable = false)
    private String respostas;
}
