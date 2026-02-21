package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.DesafioRequestDTO;
import br.com.fiap.fiap.dto.responses.DesafioResponseDTO;
import br.com.fiap.fiap.entity.Desafio;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.repository.DesafioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DesafioService {

    private final DesafioRepository desafioRepository;

    public DesafioService(DesafioRepository desafioRepository) {
        this.desafioRepository = desafioRepository;
    }

    @Transactional
    public DesafioResponseDTO criarDesafio(DesafioRequestDTO desafioRequestDTO, Usuario usuarioLogado) {
        Desafio desafio = toEntity(desafioRequestDTO);
        desafio.setUsuarioId(usuarioLogado.getUsuarioId().intValue());
        desafio.setDtCriacao(LocalDateTime.now());
        desafio.setDtAtualizacao(LocalDateTime.now());
        Desafio desafioSalvo = desafioRepository.save(desafio);
        return toResponseDTO(desafioSalvo);
    }

    @Transactional(readOnly = true)
    public List<DesafioResponseDTO> listarTodos() {
        return desafioRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DesafioResponseDTO buscarPorId(Long id) {
        Desafio desafio = desafioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Desafio não encontrado com o id: " + id));
        return toResponseDTO(desafio);
    }

    @Transactional
    public DesafioResponseDTO atualizarDesafio(Long id, DesafioRequestDTO desafioRequestDTO) {
        Desafio desafio = desafioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Desafio não encontrado com o id: " + id));

        desafio.setNome(desafioRequestDTO.getNome());
        desafio.setDescricao(desafioRequestDTO.getDescricao());
        desafio.setDtInicio(desafioRequestDTO.getDtInicio());
        desafio.setDtFim(desafioRequestDTO.getDtFim());
        desafio.setDtAtualizacao(LocalDateTime.now());

        Desafio desafioAtualizado = desafioRepository.save(desafio);
        return toResponseDTO(desafioAtualizado);
    }

    @Transactional
    public void deletarDesafio(Long id) {
        if (!desafioRepository.existsById(id)) {
            throw new RuntimeException("Desafio não encontrado com o id: " + id);
        }
        desafioRepository.deleteById(id);
    }

    private Desafio toEntity(DesafioRequestDTO dto) {
        Desafio entity = new Desafio();
        entity.setNome(dto.getNome());
        entity.setDescricao(dto.getDescricao());
        entity.setDtInicio(dto.getDtInicio());
        entity.setDtFim(dto.getDtFim());
        return entity;
    }

    public DesafioResponseDTO toResponseDTO(Desafio entity) {
        DesafioResponseDTO dto = new DesafioResponseDTO();
        dto.setDesafioId(entity.getDesafioId());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());
        dto.setDtInicio(entity.getDtInicio());
        dto.setDtFim(entity.getDtFim());
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setDtCriacao(entity.getDtCriacao());
        dto.setDtAtualizacao(entity.getDtAtualizacao());
        return dto;
    }
}
