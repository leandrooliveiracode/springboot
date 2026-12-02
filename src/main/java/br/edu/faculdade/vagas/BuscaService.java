package br.edu.faculdade.vagas;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Frente 4 · lógica de filtragem sobre o repositório da Frente 1.
 */
@Service
public class BuscaService {

    private final VagaRepository repositorio;

    public BuscaService(VagaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<VagaResposta> buscar(String area, String senioridade, Boolean aceitaIniciante) {
        return repositorio.todas().stream()
                .filter(v -> area == null || v.area().equalsIgnoreCase(area))
                .filter(v -> senioridade == null || v.senioridade().equalsIgnoreCase(senioridade))
                .filter(v -> aceitaIniciante == null || v.aceitaIniciante() == aceitaIniciante)
                .map(v -> new VagaResposta(
                        v.id(),
                        v.titulo(),
                        v.area(),
                        v.senioridade(),
                        v.local(),
                        v.aceitaIniciante(),
                        v.empresaSlug()
                ))
                .toList();
    }
}
