package br.com.fiap.fiap.repository;

import br.com.fiap.fiap.entity.Leitura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeituraRepository extends JpaRepository<Leitura, Long> {
    List<Leitura> findAllByOrderByDtAtualizacaoDesc();
    List<Leitura> findByUsuarioId(Integer usuarioId);
}
