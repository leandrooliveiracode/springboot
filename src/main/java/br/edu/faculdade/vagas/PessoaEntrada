package br.edu.faculdade.vagas;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PessoaEntrada(
        @NotBlank @Size(max = 120) String nome,
        @NotBlank @Email @Size(max = 150) String email,
        @NotBlank @Size(max = 60) String area,
        @NotBlank @Size(max = 60) String senioridade
) {
}
