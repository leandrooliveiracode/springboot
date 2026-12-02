package br.edu.faculdade.vagas;

public record PessoaResposta(
        Long id,
        String nome,
        String email,
        String area,
        String senioridade
) {
    public static PessoaResposta de(Pessoa pessoa) {
        return new PessoaResposta(
                pessoa.getId(),
                pessoa.getNome(),
                pessoa.getEmail(),
                pessoa.getArea(),
                pessoa.getSenioridade()
        );
    }
}
