package com.agenda.dto;

import com.agenda.model.Contato;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContatoRequest {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100)
    private String nome;

    @Size(max = 100)
    private String sobrenome;

    @Email(message = "E-mail inválido")
    private String email;

    @Size(max = 20)
    private String telefone;

    @Size(max = 20)
    private String celular;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataNascimento;

    @Size(max = 200)
    private String endereco;

    @Size(max = 100)
    private String cidade;

    @Size(max = 2)
    private String estado;

    @Size(max = 10)
    private String cep;

    private Contato.Categoria categoria;

    @Size(max = 500)
    private String observacoes;

    private Boolean ativo;

    public Contato toEntity() {
        return Contato.builder()
                .nome(this.nome)
                .sobrenome(this.sobrenome)
                .email(this.email)
                .telefone(this.telefone)
                .celular(this.celular)
                .dataNascimento(this.dataNascimento)
                .endereco(this.endereco)
                .cidade(this.cidade)
                .estado(this.estado)
                .cep(this.cep)
                .categoria(this.categoria != null ? this.categoria : Contato.Categoria.PESSOAL)
                .observacoes(this.observacoes)
                .build();
    }
}
