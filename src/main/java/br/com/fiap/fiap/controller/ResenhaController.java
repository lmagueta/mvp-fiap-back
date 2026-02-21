package br.com.fiap.fiap.controller;

import br.com.fiap.fiap.dto.requests.ResenhaRequestDTO;
import br.com.fiap.fiap.dto.responses.ResenhaResponseDTO;
import br.com.fiap.fiap.service.ResenhaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resenhas")
public class ResenhaController {

    private final ResenhaService resenhaService;

    public ResenhaController(ResenhaService resenhaService) {
        this.resenhaService = resenhaService;
    }

    @PostMapping
    public ResponseEntity<ResenhaResponseDTO> criarResenha(@RequestBody ResenhaRequestDTO resenhaRequestDTO) {
        ResenhaResponseDTO responseDTO = resenhaService.criarResenha(resenhaRequestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ResenhaResponseDTO>> listarTodos() {
        List<ResenhaResponseDTO> responseDTOs = resenhaService.listarTodos();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResenhaResponseDTO> buscarPorId(@PathVariable Long id) {
        ResenhaResponseDTO responseDTO = resenhaService.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResenhaResponseDTO> atualizarResenha(@PathVariable Long id, @RequestBody ResenhaRequestDTO resenhaRequestDTO) {
        ResenhaResponseDTO responseDTO = resenhaService.atualizarResenha(id, resenhaRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarResenha(@PathVariable Long id) {
        resenhaService.deletarResenha(id);
        return ResponseEntity.noContent().build();
    }
}
