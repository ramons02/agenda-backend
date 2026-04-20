package com.agenda.dto;

import com.agenda.model.Contato;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContatoResponse {

    private Long id;
    private String nome;
    private String sobrenome;
    private String nomeCompleto;
    private String email;
    private String telefone;
    private String celular;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataNascimento;

    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private Contato.Categoria categoria;
    private String observacoes;
    private Boolean ativo;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime criadoEm;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime atualizadoEm;

    public static ContatoResponse fromEntity(Contato contato) {
        return ContatoResponse.builder()
                .id(contato.getId())
                .nome(contato.getNome())
                .sobrenome(contato.getSobrenome())
                .nomeCompleto(contato.getNome() +
                        (contato.getSobrenome() != null ? " " + contato.getSobrenome() : ""))
                .email(contato.getEmail())
                .telefone(contato.getTelefone())
                .celular(contato.getCelular())
                .dataNascimento(contato.getDataNascimento())
                .endereco(contato.getEndereco())
                .cidade(contato.getCidade())
                .estado(contato.getEstado())
                .cep(contato.getCep())
                .categoria(contato.getCategoria())
                .observacoes(contato.getObservacoes())
                .ativo(contato.getAtivo())
                .criadoEm(contato.getCriadoEm())
                .atualizadoEm(contato.getAtualizadoEm())
                .build();
    }
}
