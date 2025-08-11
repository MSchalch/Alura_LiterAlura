package br.com.alura.LiterAlura.principal;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
