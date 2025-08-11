package br.com.alura.LiterAlura.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String titulo;

    @ElementCollection
    private List<String> genero = new ArrayList<>();

    @ElementCollection
    private List<String> idioma = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "livro_id")
    private List<Person> autores = new ArrayList<>();

    private Integer numeroDownloads;

    public Livro() {}

    public Livro(DadosLivro dados) {
        this.titulo = dados.titulo();
        this.genero = dados.genero();
        this.idioma = dados.idioma();
        this.autores = dados.autores()
                .stream()
                .map(Person::new)
                .toList();
        this.numeroDownloads = dados.numeroDownloads();
    }

    @Override
    public String toString() {
        return "titulo='" + titulo + '\'' +
                ", genero=" + genero +
                ", idioma=" + idioma +
                ", autores=" + autores +
                ", número de downloads=" + numeroDownloads;
    }
}