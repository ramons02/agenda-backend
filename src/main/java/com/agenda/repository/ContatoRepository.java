package com.agenda.repository;

import com.agenda.model.Contato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {

    // Buscar por email (único)
    Optional<Contato> findByEmail(String email);

    // Verificar existência por email (excluindo um ID - útil para update)
    boolean existsByEmailAndIdNot(String email, Long id);

    // Busca paginada com filtro por nome/sobrenome/email
    @Query("""
        SELECT c FROM Contato c
        WHERE c.ativo = true
        AND (
            LOWER(c.nome) LIKE LOWER(CONCAT('%', :busca, '%'))
            OR LOWER(c.sobrenome) LIKE LOWER(CONCAT('%', :busca, '%'))
            OR LOWER(c.email) LIKE LOWER(CONCAT('%', :busca, '%'))
            OR LOWER(c.telefone) LIKE LOWER(CONCAT('%', :busca, '%'))
            OR LOWER(c.celular) LIKE LOWER(CONCAT('%', :busca, '%'))
        )
        ORDER BY c.nome ASC
    """)
    Page<Contato> buscarPorTermo(@Param("busca") String busca, Pageable pageable);

    // Buscar todos ativos paginados
    Page<Contato> findByAtivoTrueOrderByNomeAsc(Pageable pageable);

    // Buscar por categoria
    List<Contato> findByCategoriaAndAtivoTrueOrderByNomeAsc(Contato.Categoria categoria);

    // Buscar por cidade
    List<Contato> findByCidadeIgnoreCaseAndAtivoTrueOrderByNomeAsc(String cidade);

    // Contar ativos
    long countByAtivoTrue();
}
