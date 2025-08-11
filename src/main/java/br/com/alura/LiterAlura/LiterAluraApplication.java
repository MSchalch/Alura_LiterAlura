package br.com.alura.LiterAlura;

import br.com.alura.LiterAlura.service.ConfiguracaoRede;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import br.com.alura.LiterAlura.repository.LivroRepository;
import br.com.alura.LiterAlura.principal.Principal;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

	@Autowired
	private LivroRepository repositorio;


	public static void main(String[] args) {
		ConfiguracaoRede.aplicarConfiguracoes();
		SpringApplication.run(LiterAluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repositorio);
		principal.exibeMenu();

	}
}
