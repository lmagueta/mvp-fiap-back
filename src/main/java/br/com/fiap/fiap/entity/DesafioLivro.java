package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "desafiolivro")
@Data
public class DesafioLivro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "desafioLivroId")
    private Long desafioLivroId;

    @Column(name = "desafioId", nullable = false)
    private Integer desafioId;

    @Column(name = "livroId", nullable = false)
    private Integer livroId;
}
