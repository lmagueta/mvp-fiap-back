package br.com.fiap.fiap.controller;

import br.com.fiap.fiap.dto.requests.LeituraRequestDTO;
import br.com.fiap.fiap.dto.requests.NotaAvaliacaoRequestDTO;
import br.com.fiap.fiap.dto.requests.NotaResenhaRequestDTO;
import br.com.fiap.fiap.dto.responses.LeituraResponseDTO;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.service.LeituraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leitura")
public class LeituraController {

    private final LeituraService leituraService;

    public LeituraController(LeituraService leituraService) {
        this.leituraService = leituraService;
    }

    @PostMapping
    public ResponseEntity<LeituraResponseDTO> criarLeitura(@RequestBody LeituraRequestDTO leituraRequestDTO, @AuthenticationPrincipal Usuario usuarioLogado) {
        LeituraResponseDTO responseDTO = leituraService.criarLeitura(leituraRequestDTO, usuarioLogado);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LeituraResponseDTO>> listarTodos() {
        List<LeituraResponseDTO> responseDTOs = leituraService.listarTodos();
        return ResponseEntity.ok(responseDTOs);
    }
    
    @GetMapping("/feed")
    public ResponseEntity<List<LeituraResponseDTO>> listarFeed() {
        List<LeituraResponseDTO> responseDTOs = leituraService.listarFeed();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeituraResponseDTO> buscarPorId(@PathVariable Long id) {
        LeituraResponseDTO responseDTO = leituraService.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }
    
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<LeituraResponseDTO>> buscarPorUsuarioId(@PathVariable Integer usuarioId) {
        List<LeituraResponseDTO> responseDTOs = leituraService.buscarPorUsuarioId(usuarioId);
        return ResponseEntity.ok(responseDTOs);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeituraResponseDTO> atualizarLeitura(@PathVariable Long id, @RequestBody LeituraRequestDTO leituraRequestDTO, @AuthenticationPrincipal Usuario usuarioLogado) {
        LeituraResponseDTO responseDTO = leituraService.atualizarLeitura(id, leituraRequestDTO, usuarioLogado);
        return ResponseEntity.ok(responseDTO);
    }
    
    @PutMapping("/{id}/nota-avaliacao")
    public ResponseEntity<LeituraResponseDTO> atualizarNotaAvaliacao(@PathVariable Long id, @RequestBody NotaAvaliacaoRequestDTO notaDto, @AuthenticationPrincipal Usuario usuarioLogado) {
        LeituraResponseDTO responseDTO = leituraService.atualizarNotaAvaliacao(id, notaDto, usuarioLogado);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}/nota-resenha")
    public ResponseEntity<LeituraResponseDTO> atualizarNotaResenha(@PathVariable Long id, @RequestBody NotaResenhaRequestDTO notaDto, @AuthenticationPrincipal Usuario usuarioLogado) {
        LeituraResponseDTO responseDTO = leituraService.atualizarNotaResenha(id, notaDto, usuarioLogado);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLeitura(@PathVariable Long id) {
        leituraService.deletarLeitura(id);
        return ResponseEntity.noContent().build();
    }
}
