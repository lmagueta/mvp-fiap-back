package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.AvaliacaoRequestDTO;
import br.com.fiap.fiap.dto.responses.AvaliacaoResponseDTO;
import br.com.fiap.fiap.entity.Avaliacao;
import br.com.fiap.fiap.repository.AvaliacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepository;

    public AvaliacaoService(AvaliacaoRepository avaliacaoRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @Transactional
    public AvaliacaoResponseDTO criarAvaliacao(AvaliacaoRequestDTO avaliacaoRequestDTO) {
        Avaliacao avaliacao = toEntity(avaliacaoRequestDTO);
        Avaliacao avaliacaoSalva = avaliacaoRepository.save(avaliacao);
        return toResponseDTO(avaliacaoSalva);
    }

    @Transactional(readOnly = true)
    public List<AvaliacaoResponseDTO> listarTodos() {
        return avaliacaoRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AvaliacaoResponseDTO buscarPorId(Long id) {
        Avaliacao avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avaliação não encontrada com o id: " + id));
        return toResponseDTO(avaliacao);
    }

    @Transactional(readOnly = true)
    public List<AvaliacaoResponseDTO> buscarPorLivroId(Integer livroId) {
        return avaliacaoRepository.findByLivroId(livroId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AvaliacaoResponseDTO atualizarAvaliacao(Long id, AvaliacaoRequestDTO avaliacaoRequestDTO) {
        Avaliacao avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avaliação não encontrada com o id: " + id));

        avaliacao.setLivroId(avaliacaoRequestDTO.getLivroId());
        avaliacao.setPerguntas(avaliacaoRequestDTO.getPerguntas());
        avaliacao.setRespostas(avaliacaoRequestDTO.getRespostas());

        Avaliacao avaliacaoAtualizada = avaliacaoRepository.save(avaliacao);
        return toResponseDTO(avaliacaoAtualizada);
    }

    @Transactional
    public void deletarAvaliacao(Long id) {
        if (!avaliacaoRepository.existsById(id)) {
            throw new RuntimeException("Avaliação não encontrada com o id: " + id);
        }
        avaliacaoRepository.deleteById(id);
    }

    private Avaliacao toEntity(AvaliacaoRequestDTO dto) {
        Avaliacao entity = new Avaliacao();
        entity.setLivroId(dto.getLivroId());
        entity.setPerguntas(dto.getPerguntas());
        entity.setRespostas(dto.getRespostas());
        return entity;
    }

    private AvaliacaoResponseDTO toResponseDTO(Avaliacao entity) {
        AvaliacaoResponseDTO dto = new AvaliacaoResponseDTO();
        dto.setAvaliacaoId(entity.getAvaliacaoId());
        dto.setLivroId(entity.getLivroId());
        dto.setPerguntas(entity.getPerguntas());
        dto.setRespostas(entity.getRespostas());
        return dto;
    }
}
