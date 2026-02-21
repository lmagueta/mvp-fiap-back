package br.com.fiap.fiap.controller;

import br.com.fiap.fiap.dto.requests.DesafioRequestDTO;
import br.com.fiap.fiap.dto.responses.DesafioResponseDTO;
import br.com.fiap.fiap.entity.Usuario;
import br.com.fiap.fiap.service.DesafioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/desafios")
public class DesafioController {

    private final DesafioService desafioService;

    public DesafioController(DesafioService desafioService) {
        this.desafioService = desafioService;
    }

    @PostMapping
    public ResponseEntity<DesafioResponseDTO> criarDesafio(@RequestBody DesafioRequestDTO desafioRequestDTO, @AuthenticationPrincipal Usuario usuarioLogado) {
        DesafioResponseDTO responseDTO = desafioService.criarDesafio(desafioRequestDTO, usuarioLogado);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DesafioResponseDTO>> listarTodos() {
        List<DesafioResponseDTO> responseDTOs = desafioService.listarTodos();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DesafioResponseDTO> buscarPorId(@PathVariable Long id) {
        DesafioResponseDTO responseDTO = desafioService.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DesafioResponseDTO> atualizarDesafio(@PathVariable Long id, @RequestBody DesafioRequestDTO desafioRequestDTO) {
        DesafioResponseDTO responseDTO = desafioService.atualizarDesafio(id, desafioRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDesafio(@PathVariable Long id) {
        desafioService.deletarDesafio(id);
        return ResponseEntity.noContent().build();
    }
}
