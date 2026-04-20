package com.agenda.controller;

import com.agenda.dto.ContatoRequest;
import com.agenda.dto.ContatoResponse;
import com.agenda.model.Contato;
import com.agenda.service.ContatoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/v1/contatos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permite CORS para o frontend Rust/WASM
public class ContatoController {

    private final ContatoService service;

    // ============================================================
    // POST /api/v1/contatos
    // Criar novo contato
    // ============================================================
    @PostMapping
    public ResponseEntity<ContatoResponse> criar(@Valid @RequestBody ContatoRequest request) {
        log.info("POST /api/v1/contatos - Criando contato: {}", request.getNome());
        ContatoResponse response = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ============================================================
    // GET /api/v1/contatos
    // Listar todos (com paginação e busca)
    // ============================================================
    @GetMapping
    public ResponseEntity<Page<ContatoResponse>> listar(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho,
            @RequestParam(required = false) String busca) {

        log.debug("GET /api/v1/contatos - pagina={}, tamanho={}, busca={}", pagina, tamanho, busca);
        Page<ContatoResponse> contatos = service.listar(pagina, tamanho, busca);
        return ResponseEntity.ok(contatos);
    }

    // ============================================================
    // GET /api/v1/contatos/{id}
    // Buscar por ID
    // ============================================================
    @GetMapping("/{id}")
    public ResponseEntity<ContatoResponse> buscarPorId(@PathVariable Long id) {
        log.debug("GET /api/v1/contatos/{}", id);
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // ============================================================
    // GET /api/v1/contatos/categoria/{categoria}
    // Buscar por categoria
    // ============================================================
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ContatoResponse>> buscarPorCategoria(
            @PathVariable Contato.Categoria categoria) {
        log.debug("GET /api/v1/contatos/categoria/{}", categoria);
        return ResponseEntity.ok(service.buscarPorCategoria(categoria));
    }

    // ============================================================
    // PUT /api/v1/contatos/{id}
    // Atualizar contato
    // ============================================================
    @PutMapping("/{id}")
    public ResponseEntity<ContatoResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ContatoRequest request) {
        log.info("PUT /api/v1/contatos/{}", id);
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    // ============================================================
    // PATCH /api/v1/contatos/{id}/desativar
    // Soft delete (desativar)
    // ============================================================
    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        log.info("PATCH /api/v1/contatos/{}/desativar", id);
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // DELETE /api/v1/contatos/{id}
    // Hard delete (remover permanentemente)
    // ============================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        log.warn("DELETE /api/v1/contatos/{}", id);
        service.deletarPermanente(id);
        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // GET /api/v1/contatos/stats
    // Estatísticas
    // ============================================================
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> estatisticas() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAtivos", service.contarAtivos());
        stats.put("categorias", Contato.Categoria.values());
        return ResponseEntity.ok(stats);
    }
}
