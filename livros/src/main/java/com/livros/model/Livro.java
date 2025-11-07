package com.livros.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.persistence.*;

@Entity
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @NotEmpty(message = "Informe um nome para o livro")
    private String nome;
    
    private int qtd;
    private double preco;
    private String status;

    // Constructors
    public Livro() {
    }

    public Livro(String nome, int qtd, double preco, String status) {
        this.nome = nome;
        this.qtd = qtd;
        this.preco = preco;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}