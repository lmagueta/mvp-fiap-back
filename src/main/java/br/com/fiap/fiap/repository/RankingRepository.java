package br.com.fiap.fiap.repository;

import br.com.fiap.fiap.entity.Ranking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RankingRepository extends JpaRepository<Ranking, Long> {
    List<Ranking> findByDesafioId(Integer desafioId);
    List<Ranking> findByDesafioIdOrderByPontosDesc(Integer desafioId);
    Optional<Ranking> findByDesafioIdAndUsuarioId(Integer desafioId, Integer usuarioId);
}
