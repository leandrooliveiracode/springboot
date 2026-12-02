package br.edu.faculdade.vagas;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PessoaService {

    private final PessoaRepository repositorio;
    private final CandidaturaRepository candidaturas;

    public PessoaService(PessoaRepository repositorio, CandidaturaRepository candidaturas) {
        this.repositorio = repositorio;
        this.candidaturas = candidaturas;
    }

    public List<PessoaResposta> listar() {
        return repositorio.findAll().stream()
                .map(PessoaResposta::de)
                .toList();
    }

    public Optional<PessoaResposta> buscarPorId(Long id) {
        return repositorio.findById(id)
                .map(PessoaResposta::de);
    }

    public PessoaResposta criar(PessoaEntrada entrada) {
        Pessoa nova = new Pessoa(
                entrada.nome(),
                entrada.email(),
                entrada.area(),
                entrada.senioridade()
        );
        return PessoaResposta.de(repositorio.save(nova));
    }

    public Optional<PessoaResposta> trocar(Long id, PessoaEntrada nova) {
        return repositorio.findById(id)
                .map(existente -> {
                    existente.trocarDados(
                            nova.nome(),
                            nova.email(),
                            nova.area(),
                            nova.senioridade()
                    );
                    return PessoaResposta.de(repositorio.save(existente));
                });
    }

    @Transactional
    public boolean apagar(Long id) {
        if (!repositorio.existsById(id)) {
            return false;
        }
        candidaturas.apagarTodasDaPessoa(id);
        repositorio.deleteById(id);
        return true;
    }
}
