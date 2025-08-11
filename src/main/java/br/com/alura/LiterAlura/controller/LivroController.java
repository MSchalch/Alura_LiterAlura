package br.com.alura.LiterAlura.controller;

import br.com.alura.LiterAlura.dto.LivroDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class LivroController {

    @GetMapping("/{id}")
    public LivroDTO ObterPorId(@PathVariable int id) {
        return null;
        //return servico.ObterPorId(id);
    }
}
