package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.RankingRequestDTO;
import br.com.fiap.fiap.dto.responses.RankingResponseDTO;
import br.com.fiap.fiap.entity.Ranking;
import br.com.fiap.fiap.repository.RankingRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class RankingService {

    private final RankingRepository rankingRepository;
    private final UsuarioService usuarioService;
    private final DesafioService desafioService;

    public RankingService(RankingRepository rankingRepository, @Lazy UsuarioService usuarioService, @Lazy DesafioService desafioService) {
        this.rankingRepository = rankingRepository;
        this.usuarioService = usuarioService;
        this.desafioService = desafioService;
    }

    @Transactional
    public RankingResponseDTO adicionarPontos(RankingRequestDTO rankingRequestDTO) {
        Optional<Ranking> rankingExistenteOpt = rankingRepository.findByDesafioIdAndUsuarioId(
                rankingRequestDTO.getDesafioId().intValue(),
                rankingRequestDTO.getUserId().intValue()
        );

        Ranking ranking;
        if (rankingExistenteOpt.isPresent()) {
            // Se já existe, soma os pontos
            ranking = rankingExistenteOpt.get();
            ranking.setPontos(ranking.getPontos() + rankingRequestDTO.getPontos());
        } else {
            // Se não existe, cria um novo
            ranking = new Ranking();
            ranking.setUsuarioId(rankingRequestDTO.getUserId().intValue());
            ranking.setDesafioId(rankingRequestDTO.getDesafioId().intValue());
            ranking.setPontos(rankingRequestDTO.getPontos());
        }

        Ranking rankingSalvo = rankingRepository.save(ranking);
        return toResponseDTO(rankingSalvo);
    }

    @Transactional(readOnly = true)
    public List<RankingResponseDTO> listarTodos() {
        return rankingRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RankingResponseDTO buscarPorId(Long id) {
        Ranking ranking = rankingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ranking não encontrado com o id: " + id));
        return toResponseDTO(ranking);
    }

    @Transactional(readOnly = true)
    public List<RankingResponseDTO> buscarPorDesafioId(Integer desafioId) {
        List<Ranking> rankingOrdenado = rankingRepository.findByDesafioIdOrderByPontosDesc(desafioId);
        AtomicInteger posicao = new AtomicInteger(1);
        return rankingOrdenado.stream()
                .map(ranking -> {
                    RankingResponseDTO dto = toResponseDTO(ranking);
                    dto.setPosicao(posicao.getAndIncrement());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RankingResponseDTO buscarPorDesafioIdEUsuarioId(Integer desafioId, Integer usuarioId) {
        List<Ranking> rankingOrdenado = rankingRepository.findByDesafioIdOrderByPontosDesc(desafioId);
        return rankingOrdenado.stream()
                .filter(ranking -> ranking.getUsuarioId().equals(usuarioId))
                .findFirst()
                .map(ranking -> {
                    RankingResponseDTO dto = toResponseDTO(ranking);
                    int pos = rankingOrdenado.indexOf(ranking) + 1;
                    dto.setPosicao(pos);
                    return dto;
                })
                .orElseThrow(() -> new RuntimeException("Ranking não encontrado para o desafio " + desafioId + " e usuário " + usuarioId));
    }

    @Transactional
    public RankingResponseDTO atualizarRanking(Long id, RankingRequestDTO rankingRequestDTO) {
        Ranking ranking = rankingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ranking não encontrado com o id: " + id));
        ranking.setPontos(rankingRequestDTO.getPontos());
        Ranking rankingAtualizado = rankingRepository.save(ranking);
        return toResponseDTO(rankingAtualizado);
    }

    @Transactional
    public void deletarRanking(Long id) {
        if (!rankingRepository.existsById(id)) {
            throw new RuntimeException("Ranking não encontrado com o id: " + id);
        }
        rankingRepository.deleteById(id);
    }

    public RankingResponseDTO toResponseDTO(Ranking entity) {
        RankingResponseDTO dto = new RankingResponseDTO();
        dto.setRankingId(entity.getRankingId());
        dto.setPontos(entity.getPontos());
        if (entity.getUsuario() != null) {
            dto.setUsuario(usuarioService.toResponseDTO(entity.getUsuario()));
        }
        if (entity.getDesafio() != null) {
            dto.setDesafio(desafioService.toResponseDTO(entity.getDesafio()));
        }
        return dto;
    }
}
