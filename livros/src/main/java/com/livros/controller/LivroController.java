package com.livros.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.livros.model.Livro;
import com.livros.service.LivroService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public @ResponseBody List<Livro> listarTodos() {
        return livroService.listarTodos();
    }

    @PostMapping
    public @ResponseBody Livro salvar(@RequestBody Livro livro) {
        return livroService.salvar(livro);
    }

    @PutMapping("/{id}")
    public @ResponseBody Livro atualizar(@PathVariable Long id, @RequestBody Livro livro) {
        return livroService.atualizar(id, livro);
    }

    @DeleteMapping("/{id}")
    public @ResponseBody void deletar(@PathVariable Long id) {
        livroService.deletar(id);
    }

    @GetMapping("/{id}")
    public @ResponseBody Optional<Livro> findById(@PathVariable Long id) {
        return livroService.findById(id);
    }
}