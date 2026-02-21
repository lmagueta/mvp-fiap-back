package br.com.fiap.fiap.controller;

import br.com.fiap.fiap.dto.requests.AvaliacaoRequestDTO;
import br.com.fiap.fiap.dto.responses.AvaliacaoResponseDTO;
import br.com.fiap.fiap.service.AvaliacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;

    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    @PostMapping
    public ResponseEntity<AvaliacaoResponseDTO> criarAvaliacao(@RequestBody AvaliacaoRequestDTO avaliacaoRequestDTO) {
        AvaliacaoResponseDTO responseDTO = avaliacaoService.criarAvaliacao(avaliacaoRequestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AvaliacaoResponseDTO>> listarTodos() {
        List<AvaliacaoResponseDTO> responseDTOs = avaliacaoService.listarTodos();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvaliacaoResponseDTO> buscarPorId(@PathVariable Long id) {
        AvaliacaoResponseDTO responseDTO = avaliacaoService.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/livro/{livroId}")
    public ResponseEntity<List<AvaliacaoResponseDTO>> buscarPorLivroId(@PathVariable Integer livroId) {
        List<AvaliacaoResponseDTO> responseDTOs = avaliacaoService.buscarPorLivroId(livroId);
        return ResponseEntity.ok(responseDTOs);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AvaliacaoResponseDTO> atualizarAvaliacao(@PathVariable Long id, @RequestBody AvaliacaoRequestDTO avaliacaoRequestDTO) {
        AvaliacaoResponseDTO responseDTO = avaliacaoService.atualizarAvaliacao(id, avaliacaoRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAvaliacao(@PathVariable Long id) {
        avaliacaoService.deletarAvaliacao(id);
        return ResponseEntity.noContent().build();
    }
}
