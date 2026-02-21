package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.LeituraRequestDTO;
import br.com.fiap.fiap.dto.requests.NotaAvaliacaoRequestDTO;
import br.com.fiap.fiap.dto.requests.NotaResenhaRequestDTO;
import br.com.fiap.fiap.dto.requests.RankingRequestDTO;
import br.com.fiap.fiap.dto.responses.LeituraResponseDTO;
import br.com.fiap.fiap.entity.DesafioLivro;
import br.com.fiap.fiap.entity.Leitura;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.repository.DesafioLivroRepository;
import br.com.fiap.fiap.repository.LeituraRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LeituraService {

    private final LeituraRepository leituraRepository;
    private final DesafioLivroRepository desafioLivroRepository;
    private final RankingService rankingService;
    private final UsuarioService usuarioService;
    private final LivroService livroService;

    public LeituraService(LeituraRepository leituraRepository, DesafioLivroRepository desafioLivroRepository, @Lazy RankingService rankingService, @Lazy UsuarioService usuarioService, @Lazy LivroService livroService) {
        this.leituraRepository = leituraRepository;
        this.desafioLivroRepository = desafioLivroRepository;
        this.rankingService = rankingService;
        this.usuarioService = usuarioService;
        this.livroService = livroService;
    }

    @Transactional
    public LeituraResponseDTO criarLeitura(LeituraRequestDTO leituraRequestDTO, Usuario usuarioLogado) {
        Leitura leitura = new Leitura();
        leitura.setUsuarioId(usuarioLogado.getUsuarioId().intValue());
        leitura.setLivroId(leituraRequestDTO.getLivroId().intValue());
        leitura.setProgresso(leituraRequestDTO.getProgresso());
        leitura.setNotaAvaliacao(0);
        leitura.setNotaResenha(0);
        leitura.setDtAtualizacao(LocalDateTime.now());
        Leitura leituraSalva = leituraRepository.save(leitura);
        return toResponseDTO(leituraSalva);
    }

    @Transactional(readOnly = true)
    public List<LeituraResponseDTO> listarTodos() {
        return leituraRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<LeituraResponseDTO> listarFeed() {
        return leituraRepository.findAllByOrderByDtAtualizacaoDesc().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public LeituraResponseDTO buscarPorId(Long id) {
        Leitura leitura = leituraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leitura não encontrada com o id: " + id));
        return toResponseDTO(leitura);
    }
    
    @Transactional(readOnly = true)
    public List<LeituraResponseDTO> buscarPorUsuarioId(Integer usuarioId) {
        return leituraRepository.findByUsuarioId(usuarioId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public LeituraResponseDTO atualizarLeitura(Long id, LeituraRequestDTO leituraRequestDTO, Usuario usuarioLogado) {
        Leitura leitura = leituraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leitura não encontrada com o id: " + id));

        leitura.setProgresso(leituraRequestDTO.getProgresso());
        leitura.setDtAtualizacao(LocalDateTime.now());

        if (leituraRequestDTO.getProgresso() == 100) {
            adicionarPontosSeFizerParteDeDesafio(leitura, usuarioLogado, 10);
        }

        Leitura leituraAtualizada = leituraRepository.save(leitura);
        return toResponseDTO(leituraAtualizada);
    }
    
    @Transactional
    public LeituraResponseDTO atualizarNotaAvaliacao(Long id, NotaAvaliacaoRequestDTO notaDto, Usuario usuarioLogado) {
        Leitura leitura = leituraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leitura não encontrada com o id: " + id));
        leitura.setNotaAvaliacao(notaDto.getNotaAvaliacao());
        leitura.setDtAtualizacao(LocalDateTime.now());
        
        adicionarPontosSeFizerParteDeDesafio(leitura, usuarioLogado, notaDto.getNotaAvaliacao());

        Leitura leituraAtualizada = leituraRepository.save(leitura);
        return toResponseDTO(leituraAtualizada);
    }

    @Transactional
    public LeituraResponseDTO atualizarNotaResenha(Long id, NotaResenhaRequestDTO notaDto, Usuario usuarioLogado) {
        Leitura leitura = leituraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leitura não encontrada com o id: " + id));
        leitura.setNotaResenha(notaDto.getNotaResenha());
        leitura.setDtAtualizacao(LocalDateTime.now());
        
        adicionarPontosSeFizerParteDeDesafio(leitura, usuarioLogado, notaDto.getNotaResenha());
        
        Leitura leituraAtualizada = leituraRepository.save(leitura);
        return toResponseDTO(leituraAtualizada);
    }

    @Transactional
    public void deletarLeitura(Long id) {
        if (!leituraRepository.existsById(id)) {
            throw new RuntimeException("Leitura não encontrada com o id: " + id);
        }
        leituraRepository.deleteById(id);
    }

    private void adicionarPontosSeFizerParteDeDesafio(Leitura leitura, Usuario usuario, int pontos) {
        Optional<DesafioLivro> desafioLivroOpt = desafioLivroRepository.findByLivroId(leitura.getLivroId());
        if (desafioLivroOpt.isPresent()) {
            DesafioLivro desafioLivro = desafioLivroOpt.get();
            RankingRequestDTO rankingRequest = new RankingRequestDTO();
            rankingRequest.setDesafioId(desafioLivro.getDesafioId().longValue());
            rankingRequest.setUserId(usuario.getUsuarioId());
            rankingRequest.setPontos(pontos);
            rankingService.adicionarPontos(rankingRequest);
        }
    }

    public LeituraResponseDTO toResponseDTO(Leitura entity) {
        LeituraResponseDTO dto = new LeituraResponseDTO();
        dto.setLeituraId(entity.getLeituraId());
        dto.setProgresso(entity.getProgresso());
        dto.setNotaAvaliacao(entity.getNotaAvaliacao());
        dto.setNotaResenha(entity.getNotaResenha());
        dto.setDtAtualizacao(entity.getDtAtualizacao());
        
        if (entity.getUsuario() != null) {
            dto.setUsuario(usuarioService.toResponseDTO(entity.getUsuario()));
        }
        if (entity.getLivro() != null) {
            dto.setLivro(livroService.toResponseDTO(entity.getLivro()));
        }

        return dto;
    }
}
