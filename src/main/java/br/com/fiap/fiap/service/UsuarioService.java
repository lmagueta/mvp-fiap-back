package br.com.fiap.fiap.service;

import br.com.fiap.fiap.dto.requests.UsuarioRequestDTO;
import br.com.fiap.fiap.dto.responses.UsuarioResponseDTO;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = toEntity(usuarioRequestDTO);
        usuario.setDtCriacao(LocalDateTime.now());
        usuario.setDtAtualizacao(LocalDateTime.now());
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return toResponseDTO(usuarioSalvo);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o id: " + id));
        return toResponseDTO(usuario);
    }

    @Transactional
    public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o id: " + id));

        usuario.setNome(usuarioRequestDTO.getNome());
        usuario.setEmail(usuarioRequestDTO.getEmail());
        if (usuarioRequestDTO.getSenha() != null && !usuarioRequestDTO.getSenha().isEmpty()) {
            usuario.setSenha(passwordEncoder.encode(usuarioRequestDTO.getSenha()));
        }
        usuario.setCargoId(usuarioRequestDTO.getCargoId());
        usuario.setDisciplina(usuarioRequestDTO.getDisciplina());
        usuario.setTurma(usuarioRequestDTO.getTurma());
        usuario.setFoto(usuarioRequestDTO.getFoto());
        usuario.setCitacao(usuarioRequestDTO.getCitacao());
        usuario.setDescricao(usuarioRequestDTO.getDescricao());
        usuario.setDtAtualizacao(LocalDateTime.now());

        Usuario usuarioAtualizado = usuarioRepository.save(usuario);
        return toResponseDTO(usuarioAtualizado);
    }

    @Transactional
    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado com o id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    private Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario entity = new Usuario();
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setSenha(passwordEncoder.encode(dto.getSenha()));
        entity.setCargoId(dto.getCargoId());
        entity.setDisciplina(dto.getDisciplina());
        entity.setTurma(dto.getTurma());
        entity.setFoto(dto.getFoto());
        entity.setCitacao(dto.getCitacao());
        entity.setDescricao(dto.getDescricao());
        return entity;
    }

    public UsuarioResponseDTO toResponseDTO(Usuario entity) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setNome(entity.getNome());
        dto.setEmail(entity.getEmail());
        dto.setCargoId(entity.getCargoId());
        dto.setDisciplina(entity.getDisciplina());
        dto.setTurma(entity.getTurma());
        dto.setFoto(entity.getFoto());
        dto.setCitacao(entity.getCitacao());
        dto.setDescricao(entity.getDescricao());
        dto.setDtCriacao(entity.getDtCriacao());
        dto.setDtAtualizacao(entity.getDtAtualizacao());
        return dto;
    }
}
