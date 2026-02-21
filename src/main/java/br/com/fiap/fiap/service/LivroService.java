package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.LivroRequestDTO;
import br.com.fiap.fiap.dto.responses.LivroResponseDTO;
import br.com.fiap.fiap.entity.Livro;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.repository.LivroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    @Transactional
    public LivroResponseDTO criarLivro(LivroRequestDTO livroRequestDTO, Usuario usuarioLogado) {
        Livro livro = toEntity(livroRequestDTO);
        livro.setUsuarioId(usuarioLogado.getUsuarioId().intValue());
        livro.setDtCriacao(LocalDateTime.now());
        livro.setDtAtualizacao(LocalDateTime.now());
        Livro livroSalvo = livroRepository.save(livro);
        return toResponseDTO(livroSalvo);
    }

    @Transactional(readOnly = true)
    public List<LivroResponseDTO> listarTodos() {
        return livroRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO buscarPorId(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com o id: " + id));
        return toResponseDTO(livro);
    }

    @Transactional
    public LivroResponseDTO atualizarLivro(Long id, LivroRequestDTO livroRequestDTO) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com o id: " + id));

        livro.setNome(livroRequestDTO.getNome());
        livro.setDescricao(livroRequestDTO.getDescricao());
        livro.setFoto(livroRequestDTO.getFoto());
        livro.setAutor(livroRequestDTO.getAutor());
        livro.setAnoPublicacao(livroRequestDTO.getAnoPublicacao());
        livro.setDtAtualizacao(LocalDateTime.now());

        Livro livroAtualizado = livroRepository.save(livro);
        return toResponseDTO(livroAtualizado);
    }

    @Transactional
    public void deletarLivro(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new RuntimeException("Livro não encontrado com o id: " + id);
        }
        livroRepository.deleteById(id);
    }

    private Livro toEntity(LivroRequestDTO dto) {
        Livro entity = new Livro();
        entity.setNome(dto.getNome());
        entity.setDescricao(dto.getDescricao());
        entity.setFoto(dto.getFoto());
        entity.setAutor(dto.getAutor());
        entity.setAnoPublicacao(dto.getAnoPublicacao());
        return entity;
    }

    public LivroResponseDTO toResponseDTO(Livro entity) {
        LivroResponseDTO dto = new LivroResponseDTO();
        dto.setLivroId(entity.getLivroId());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());
        dto.setFoto(entity.getFoto());
        dto.setAutor(entity.getAutor());
        dto.setAnoPublicacao(entity.getAnoPublicacao());
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setDtCriacao(entity.getDtCriacao());
        dto.setDtAtualizacao(entity.getDtAtualizacao());
        return dto;
    }
}
