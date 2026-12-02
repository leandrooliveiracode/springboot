package br.edu.faculdade.vagas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Frente 2 · o contrato de entrada — o que o cliente MANDA.
 */
public record EmpresaEntrada(
        @NotBlank(message = "o nome é obrigatório")
        @Size(max = 120)
        String nome,

        @NotBlank(message = "o slug é obrigatório")
        @Size(max = 60)
        @Pattern(regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$", message = "o slug deve usar letras minúsculas, números e hífens")
        String slug,

        @Size(max = 120)
        String site,

        @Size(max = 500)
        String descricao
) { }
