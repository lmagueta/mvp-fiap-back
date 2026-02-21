package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarioLivro")
@Data
public class Leitura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuarioLivroId")
    private Long leituraId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuarioId", insertable = false, updatable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livroId", insertable = false, updatable = false)
    private Livro livro;
    
    @Column(name = "usuarioId", nullable = false)
    private Integer usuarioId;

    @Column(name = "livroId", nullable = false)
    private Integer livroId;

    @Column(name = "progresso", nullable = false)
    private Integer progresso;

    @Column(name = "notaAvaliacao")
    private Integer notaAvaliacao;

    @Column(name = "notaResenha")
    private Integer notaResenha;

    @Column(name = "dtAtualizacao")
    private LocalDateTime dtAtualizacao;
}
