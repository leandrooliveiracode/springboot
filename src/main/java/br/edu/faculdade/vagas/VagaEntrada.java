package br.edu.faculdade.vagas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VagaEntrada(
        @NotBlank @Size(max = 120) String titulo,
        @NotBlank @Size(max = 60) String area,
        @NotBlank @Size(max = 60) String senioridade,
        @NotNull Boolean aceitaIniciante,
        @Size(max = 2000) String descricao
) {
}
