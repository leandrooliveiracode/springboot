package br.edu.faculdade.vagas;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Frente 2 · regras de negócio e tradução de DTOs de Empresa.
 */
@Service
public class EmpresaService {

    private final EmpresaRepository repositorio;

    public EmpresaService(EmpresaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<EmpresaResposta> listar() {
        return repositorio.todas().stream()
                .map(EmpresaResposta::de)
                .toList();
    }

    public Optional<EmpresaResposta> buscarPorSlug(String slug) {
        return repositorio.porSlug(slug)
                .map(EmpresaResposta::de);
    }

    public EmpresaResposta criar(EmpresaEntrada entrada) {
        if (repositorio.porSlug(entrada.slug()).isPresent()) {
            throw new RecursoJaExiste("Empresa", entrada.slug());
        }
        Empresa comId = new Empresa(
                UUID.randomUUID().toString(),
                entrada.nome(),
                entrada.slug(),
                entrada.site(),
                entrada.descricao()
        );
        return EmpresaResposta.de(repositorio.salvar(comId));
    }

    public boolean apagar(String slug) {
        return repositorio.remover(slug);
    }
}
