package br.edu.faculdade.vagas;

public class RecursoJaExiste extends RuntimeException {
    public RecursoJaExiste(String recurso, String identificador) {
        super(recurso + " já existe com identificador: " + identificador);
    }
}
