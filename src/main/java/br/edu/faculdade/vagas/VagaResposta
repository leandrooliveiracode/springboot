package br.edu.faculdade.vagas;

public record VagaResposta(
        Long id,
        String titulo,
        String area,
        String senioridade,
        boolean aceitaIniciante
) {
    public static VagaResposta de(Vaga vaga) {
        return new VagaResposta(
                vaga.getId(),
                vaga.getTitulo(),
                vaga.getArea(),
                vaga.getSenioridade(),
                vaga.isAceitaIniciante()
        );
    }
}
