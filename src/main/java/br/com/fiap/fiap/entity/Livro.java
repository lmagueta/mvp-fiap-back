package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "livro")
@Data
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "livroId")
    private Long livroId;

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Lob
    @Column(name = "descricao")
    private String descricao;

    @Lob
    @Column(name = "foto")
    private String foto;

    @Column(name = "autor", nullable = false, length = 150)
    private String autor;

    @Column(name = "anoPublicacao")
    private Integer anoPublicacao;

    @Column(name = "usuarioId", nullable = false)
    private Integer usuarioId;

    @Column(name = "dtCriacao")
    private LocalDateTime dtCriacao;

    @Column(name = "dtAtualizacao")
    private LocalDateTime dtAtualizacao;
}
