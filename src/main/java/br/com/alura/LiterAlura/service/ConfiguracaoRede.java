package br.com.alura.LiterAlura.service;

public class ConfiguracaoRede {

    public static void aplicarConfiguracoes() {
        System.setProperty("java.net.preferIPv4Stack", "true");
        System.setProperty("http.proxyHost", "");
        System.setProperty("http.proxyPort", "");
        System.setProperty("https.proxyHost", "");
        System.setProperty("https.proxyPort", "");
    }
}