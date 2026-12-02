package br.edu.faculdade.vagas;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vaga")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false)
    private String senioridade;

    @Column(nullable = false)
    private boolean aceitaIniciante;

    @Column(columnDefinition = "text")
    private String descricao;

    protected Vaga() {
    }

    public Vaga(
            String titulo,
            String area,
            String senioridade,
            boolean aceitaIniciante,
            String descricao
    ) {
        this.titulo = titulo;
        this.area = area;
        this.senioridade = senioridade;
        this.aceitaIniciante = aceitaIniciante;
        this.descricao = descricao;
    }

    public void trocarDados(
            String titulo,
            String area,
            String senioridade,
            boolean aceitaIniciante,
            String descricao
    ) {
        this.titulo = titulo;
        this.area = area;
        this.senioridade = senioridade;
        this.aceitaIniciante = aceitaIniciante;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArea() {
        return area;
    }

    public String getSenioridade() {
        return senioridade;
    }

    public boolean isAceitaIniciante() {
        return aceitaIniciante;
    }

    public String getDescricao() {
        return descricao;
    }
}
