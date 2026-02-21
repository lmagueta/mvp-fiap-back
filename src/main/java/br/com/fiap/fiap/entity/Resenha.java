package br.com.fiap.fiap.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "resenha")
@Data
public class Resenha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resenhaId")
    private Long resenhaId;

    @Column(name = "usuarioLivroId", nullable = false)
    private Integer usuarioLivroId;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Lob
    @Column(name = "resenha", nullable = false)
    private String resenha;
}
