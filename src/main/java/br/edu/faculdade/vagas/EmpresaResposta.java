package br.edu.faculdade.vagas;

/**
 * Frente 2 · o contrato de saída — o que a API DEVOLVE.
 */
public record EmpresaResposta(
    String id,
    String nome,
    String slug,
    String site,
    String descricao
) {
    public static EmpresaResposta de(Empresa e) {
        return new EmpresaResposta(e.id(), e.nome(), e.slug(), e.site(), e.descricao());
    }
}
