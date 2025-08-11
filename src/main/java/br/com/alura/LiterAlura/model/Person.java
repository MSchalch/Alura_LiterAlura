package br.com.alura.LiterAlura.model;


import jakarta.persistence.*;

@Entity
@Table(name = "autores")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer anoNascimento;
    private Integer anoMorte;

    public Person() {}

    public Person(DadosPerson dados) {
        this.nome = dados.nome();
        this.anoNascimento = dados.ano_nascimento();
        this.anoMorte = dados.ano_morte();
    }

    // Getters, setters, equals, hashCode

    @Override
    public String toString() {
        return nome + " (" + anoNascimento + " - " + anoMorte + ")";
    }
}