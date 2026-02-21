package br.com.fiap.fiap.repository;

import br.com.fiap.fiap.entity.DesafioLivro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DesafioLivroRepository extends JpaRepository<DesafioLivro, Long> {
    Optional<DesafioLivro> findByLivroId(Integer livroId);
}
