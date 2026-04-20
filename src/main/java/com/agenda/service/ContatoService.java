package com.agenda.service;

import com.agenda.dto.ContatoRequest;
import com.agenda.dto.ContatoResponse;
import com.agenda.exception.ContatoNaoEncontradoException;
import com.agenda.exception.EmailJaCadastradoException;
import com.agenda.model.Contato;
import com.agenda.repository.ContatoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContatoService {

    private final ContatoRepository repository;

    // ============================================================
    // CREATE
    // ============================================================
    @Transactional
    public ContatoResponse criar(ContatoRequest request) {
        log.info("Criando contato: {}", request.getNome());

        // Verificar email duplicado
        if (StringUtils.hasText(request.getEmail())) {
            repository.findByEmail(request.getEmail()).ifPresent(c -> {
                throw new EmailJaCadastradoException(request.getEmail());
            });
        }

        Contato contato = request.toEntity();
        Contato salvo = repository.save(contato);

        log.info("Contato criado com id: {}", salvo.getId());
        return ContatoResponse.fromEntity(salvo);
    }

    // ============================================================
    // READ - Listar todos (paginado)
    // ============================================================
    @Transactional(readOnly = true)
    public Page<ContatoResponse> listar(int pagina, int tamanho, String busca) {
        Pageable pageable = PageRequest.of(pagina, tamanho, Sort.by("nome").ascending());

        Page<Contato> contatos;
        if (StringUtils.hasText(busca)) {
            contatos = repository.buscarPorTermo(busca.trim(), pageable);
        } else {
            contatos = repository.findByAtivoTrueOrderByNomeAsc(pageable);
        }

        return contatos.map(ContatoResponse::fromEntity);
    }

    // ============================================================
    // READ - Buscar por ID
    // ============================================================
    @Transactional(readOnly = true)
    public ContatoResponse buscarPorId(Long id) {
        log.debug("Buscando contato id: {}", id);
        Contato contato = encontrarPorId(id);
        return ContatoResponse.fromEntity(contato);
    }

    // ============================================================
    // READ - Buscar por Categoria
    // ============================================================
    @Transactional(readOnly = true)
    public List<ContatoResponse> buscarPorCategoria(Contato.Categoria categoria) {
        return repository.findByCategoriaAndAtivoTrueOrderByNomeAsc(categoria)
                .stream()
                .map(ContatoResponse::fromEntity)
                .toList();
    }

    // ============================================================
    // UPDATE
    // ============================================================
    @Transactional
    public ContatoResponse atualizar(Long id, ContatoRequest request) {
        log.info("Atualizando contato id: {}", id);

        Contato contato = encontrarPorId(id);

        // Verificar email duplicado (excluindo o próprio contato)
        if (StringUtils.hasText(request.getEmail()) &&
                !request.getEmail().equals(contato.getEmail())) {
            if (repository.existsByEmailAndIdNot(request.getEmail(), id)) {
                throw new EmailJaCadastradoException(request.getEmail());
            }
        }

        // Atualizar campos
        if (StringUtils.hasText(request.getNome())) contato.setNome(request.getNome());
        if (request.getSobrenome() != null) contato.setSobrenome(request.getSobrenome());
        if (request.getEmail() != null) contato.setEmail(request.getEmail());
        if (request.getTelefone() != null) contato.setTelefone(request.getTelefone());
        if (request.getCelular() != null) contato.setCelular(request.getCelular());
        if (request.getDataNascimento() != null) contato.setDataNascimento(request.getDataNascimento());
        if (request.getEndereco() != null) contato.setEndereco(request.getEndereco());
        if (request.getCidade() != null) contato.setCidade(request.getCidade());
        if (request.getEstado() != null) contato.setEstado(request.getEstado());
        if (request.getCep() != null) contato.setCep(request.getCep());
        if (request.getCategoria() != null) contato.setCategoria(request.getCategoria());
        if (request.getObservacoes() != null) contato.setObservacoes(request.getObservacoes());
        if (request.getAtivo() != null) contato.setAtivo(request.getAtivo());

        Contato atualizado = repository.save(contato);
        log.info("Contato id {} atualizado com sucesso", id);
        return ContatoResponse.fromEntity(atualizado);
    }

    // ============================================================
    // DELETE - Soft delete (desativar)
    // ============================================================
    @Transactional
    public void deletar(Long id) {
        log.info("Deletando contato id: {}", id);
        Contato contato = encontrarPorId(id);
        contato.setAtivo(false);
        repository.save(contato);
        log.info("Contato id {} desativado", id);
    }

    // ============================================================
    // DELETE - Hard delete (remover permanentemente)
    // ============================================================
    @Transactional
    public void deletarPermanente(Long id) {
        log.warn("Deletando permanentemente contato id: {}", id);
        if (!repository.existsById(id)) {
            throw new ContatoNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    // ============================================================
    // Estatísticas
    // ============================================================
    @Transactional(readOnly = true)
    public long contarAtivos() {
        return repository.countByAtivoTrue();
    }

    // ============================================================
    // Helper privado
    // ============================================================
    private Contato encontrarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNaoEncontradoException(id));
    }
}
