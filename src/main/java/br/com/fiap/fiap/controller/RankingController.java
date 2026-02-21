package br.com.fiap.fiap.controller;

import br.com.fiap.fiap.dto.requests.RankingRequestDTO;
import br.com.fiap.fiap.dto.responses.RankingResponseDTO;
import br.com.fiap.fiap.service.RankingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ranking")
public class RankingController {

    private final RankingService rankingService;

    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @PostMapping
    public ResponseEntity<RankingResponseDTO> criarRanking(@RequestBody RankingRequestDTO rankingRequestDTO) {
        RankingResponseDTO responseDTO = rankingService.adicionarPontos(rankingRequestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RankingResponseDTO>> listarTodos() {
        List<RankingResponseDTO> responseDTOs = rankingService.listarTodos();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RankingResponseDTO> buscarPorId(@PathVariable Long id) {
        RankingResponseDTO responseDTO = rankingService.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/desafio/{desafioId}")
    public ResponseEntity<List<RankingResponseDTO>> buscarPorDesafioId(@PathVariable Integer desafioId) {
        List<RankingResponseDTO> responseDTOs = rankingService.buscarPorDesafioId(desafioId);
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/search")
    public ResponseEntity<RankingResponseDTO> buscarPorDesafioIdEUsuarioId(@RequestParam Integer desafioId, @RequestParam Integer usuarioId) {
        RankingResponseDTO responseDTO = rankingService.buscarPorDesafioIdEUsuarioId(desafioId, usuarioId);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RankingResponseDTO> atualizarRanking(@PathVariable Long id, @RequestBody RankingRequestDTO rankingRequestDTO) {
        RankingResponseDTO responseDTO = rankingService.atualizarRanking(id, rankingRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRanking(@PathVariable Long id) {
        rankingService.deletarRanking(id);
        return ResponseEntity.noContent().build();
    }
}
