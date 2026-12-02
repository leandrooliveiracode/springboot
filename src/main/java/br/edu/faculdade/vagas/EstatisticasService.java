package br.edu.faculdade.vagas;

import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Frente 4 · cálculos e números do catálogo de vagas.
 */
@Service
public class EstatisticasService {

    private final VagaRepository repositorio;

    public EstatisticasService(VagaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Map<String, Object> resumo() {
        List<Vaga> todas = repositorio.todas();

        long totalDeVagas = todas.size();
        long aceitamIniciante = todas.stream()
                .filter(Vaga::aceitaIniciante)
                .count();

        Map<String, Long> porArea = todas.stream()
                .collect(Collectors.groupingBy(
                        Vaga::area,
                        TreeMap::new,
                        Collectors.counting()
                ));

        Map<String, Long> porSenioridade = todas.stream()
                .collect(Collectors.groupingBy(
                        Vaga::senioridade,
                        TreeMap::new,
                        Collectors.counting()
                ));

        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("totalDeVagas", totalDeVagas);
        resultado.put("aceitamIniciante", aceitamIniciante);
        resultado.put("porArea", porArea);
        resultado.put("porSenioridade", porSenioridade);

        return resultado;
    }
}
