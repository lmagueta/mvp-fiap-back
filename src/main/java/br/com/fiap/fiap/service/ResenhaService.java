package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.ResenhaRequestDTO;
import br.com.fiap.fiap.dto.responses.ResenhaResponseDTO;
import br.com.fiap.fiap.entity.Resenha;
import br.com.fiap.fiap.repository.ResenhaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResenhaService {

    private final ResenhaRepository resenhaRepository;

    public ResenhaService(ResenhaRepository resenhaRepository) {
        this.resenhaRepository = resenhaRepository;
    }

    @Transactional
    public ResenhaResponseDTO criarResenha(ResenhaRequestDTO resenhaRequestDTO) {
        Resenha resenha = toEntity(resenhaRequestDTO);
        Resenha resenhaSalva = resenhaRepository.save(resenha);
        return toResponseDTO(resenhaSalva);
    }

    @Transactional(readOnly = true)
    public List<ResenhaResponseDTO> listarTodos() {
        return resenhaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ResenhaResponseDTO buscarPorId(Long id) {
        Resenha resenha = resenhaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resenha não encontrada com o id: " + id));
        return toResponseDTO(resenha);
    }

    @Transactional
    public ResenhaResponseDTO atualizarResenha(Long id, ResenhaRequestDTO resenhaRequestDTO) {
        Resenha resenha = resenhaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resenha não encontrada com o id: " + id));

        resenha.setTitulo(resenhaRequestDTO.getTitulo());
        resenha.setResenha(resenhaRequestDTO.getResenha());
        resenha.setUsuarioLivroId(resenhaRequestDTO.getLeituraId().intValue());

        Resenha resenhaAtualizada = resenhaRepository.save(resenha);
        return toResponseDTO(resenhaAtualizada);
    }

    @Transactional
    public void deletarResenha(Long id) {
        if (!resenhaRepository.existsById(id)) {
            throw new RuntimeException("Resenha não encontrada com o id: " + id);
        }
        resenhaRepository.deleteById(id);
    }

    private Resenha toEntity(ResenhaRequestDTO dto) {
        Resenha entity = new Resenha();
        entity.setUsuarioLivroId(dto.getLeituraId().intValue());
        entity.setTitulo(dto.getTitulo());
        entity.setResenha(dto.getResenha());
        return entity;
    }

    private ResenhaResponseDTO toResponseDTO(Resenha entity) {
        ResenhaResponseDTO dto = new ResenhaResponseDTO();
        dto.setResenhaId(entity.getResenhaId());
        dto.setLeituraId(entity.getUsuarioLivroId().longValue());
        dto.setTitulo(entity.getTitulo());
        dto.setResenha(entity.getResenha());
        return dto;
    }
}
