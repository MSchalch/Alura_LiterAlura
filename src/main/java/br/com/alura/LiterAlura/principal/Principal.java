package br.com.alura.LiterAlura.principal;

import br.com.alura.LiterAlura.model.DadosLivro;
import br.com.alura.LiterAlura.model.Livro;
import br.com.alura.LiterAlura.model.ResultadoBusca;
import br.com.alura.LiterAlura.repository.LivroRepository;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Principal {

    private String ENDERECO="https://gutendex.com/books?search=";
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private Scanner leitura = new Scanner(System.in);

    private LivroRepository repositorio;
    public Principal(LivroRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu() {
        var opcao = -1;
        while(opcao != 0){
            var menu = """
                    1 - Buscar livro
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Opção 1");
                    buscarLivroWeb();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void buscarLivroWeb() {
        DadosLivro dados = getDadosLivro();
        Livro livro = new Livro(dados);
        repositorio.save(livro);
        System.out.println(dados);
    }

    private DadosLivro getDadosLivro() {
        System.out.println("Digite o nome do livro para busca");
        var nomeLivro = leitura.nextLine();

        String encodedQuery = URLEncoder.encode(nomeLivro, StandardCharsets.UTF_8);
        var url = ENDERECO + encodedQuery;
        System.out.println("URL gerada: " + url);

        var json = consumo.obterDados(url);
        System.out.println("JSON retornado:\n" + json);

        if (json == null || json.isBlank()) {
            throw new RuntimeException("A resposta da API está vazia. Verifique a URL ou a conexão.");
        }

        ResultadoBusca resultado = conversor.obterDados(json, ResultadoBusca.class);

        if (resultado.results().isEmpty()) {
            throw new RuntimeException("Nenhum livro encontrado com esse nome.");
        }

        return resultado.results().get(0);
    }

//    private DadosLivro getDadosLivro() {
//        System.out.println("Digite o nome do livro para busca");
//        var nomeLivro = leitura.nextLine();
//
//
//        String encodedQuery = URLEncoder.encode(nomeLivro, StandardCharsets.UTF_8);
//        var json = consumo.obterDados(ENDERECO + encodedQuery);
//
//        System.out.println("JSON retornado:\n" + json);
//
//
//        ResultadoBusca resultado = conversor.obterDados(json, ResultadoBusca.class);
//
//
//        if (resultado.results().isEmpty()) {
//            throw new RuntimeException("Nenhum livro encontrado com esse nome.");
//        }
//
//        return resultado.results().get(0);
//    }
}
