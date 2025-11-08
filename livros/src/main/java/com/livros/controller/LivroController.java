package com.livros.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.livros.model.Livro;
import com.livros.service.LivroService;

import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    @Operation(summary="Lista todos os livros cadastrados.")
    public @ResponseBody List<Livro> listarTodos() {
        return livroService.listarTodos();
    }

    @PostMapping
    @Operation(summary="Salva um novo registro no banco de dados.")
    public @ResponseBody Livro salvar(@RequestBody Livro livro) {
        return livroService.salvar(livro);
    }

    @PutMapping("/{id}")
    @Operation(summary="Atualiza um registro do banco de dados pelo ID.")
    public @ResponseBody Livro atualizar(@PathVariable Long id, @RequestBody Livro livro) {
        return livroService.atualizar(id, livro);
    }

    @DeleteMapping("/{id}")
    @Operation(summary="Deleta um registro do banco de dados pelo ID.")
    public @ResponseBody void deletar(@PathVariable Long id) {
        livroService.deletar(id);
    }

    @GetMapping("/{id}")
    @Operation(summary="Retorna um registro do banco de dados pelo ID.")
    public @ResponseBody Optional<Livro> findById(@PathVariable Long id) {
        return livroService.findById(id);
    }
}