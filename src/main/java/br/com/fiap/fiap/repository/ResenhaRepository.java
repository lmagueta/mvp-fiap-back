package br.com.fiap.fiap.repository;

import br.com.fiap.fiap.entity.Resenha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResenhaRepository extends JpaRepository<Resenha, Long> {
}
