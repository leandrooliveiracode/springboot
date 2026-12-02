package br.edu.faculdade.vagas;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class VagaService {

    private final VagaRepository repositorio;

    public VagaService(VagaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<VagaResposta> listar() {
        return repositorio.findAll().stream()
                .map(VagaResposta::de)
                .toList();
    }

    public Optional<VagaResposta> buscarPorId(Long id) {
        return repositorio.findById(id)
                .map(VagaResposta::de);
    }

    public VagaResposta criar(VagaEntrada entrada) {
        Vaga nova = new Vaga(
                entrada.titulo(),
                entrada.area(),
                entrada.senioridade(),
                entrada.aceitaIniciante(),
                entrada.descricao()
        );
        return VagaResposta.de(repositorio.save(nova));
    }

    public Optional<VagaResposta> trocar(Long id, VagaEntrada nova) {
        return repositorio.findById(id)
                .map(existente -> {
                    existente.trocarDados(
                            nova.titulo(),
                            nova.area(),
                            nova.senioridade(),
                            nova.aceitaIniciante(),
                            nova.descricao()
                    );
                    return VagaResposta.de(repositorio.save(existente));
                });
    }

    public boolean apagar(Long id) {
        if (!repositorio.existsById(id)) {
            return false;
        }
        repositorio.deleteById(id);
        return true;
    }
}
