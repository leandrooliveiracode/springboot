package br.edu.faculdade.vagas;

import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Frente 4 · busca de vagas com filtros opcionais.
 */
@RestController
@RequestMapping("/vagas")
public class BuscaController {

    private final BuscaService servico;

    public BuscaController(BuscaService servico) {
        this.servico = servico;
    }

    @GetMapping("/busca")
    public List<VagaResposta> buscar(
            @RequestParam(required = false) @Size(max = 60) String area,
            @RequestParam(required = false) @Size(max = 60) String senioridade,
            @RequestParam(required = false) Boolean aceitaIniciante) {
        return servico.buscar(area, senioridade, aceitaIniciante);
    }
}
