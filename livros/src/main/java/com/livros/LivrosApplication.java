package com.livros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
	info = @Info(
		title = "API de Livros",
		version = "1.0",
		description = "API de Livros desenvolvida como trabalho da discipina de Programação Orientada a Objetos."
	)
)
@SpringBootApplication
public class LivrosApplication {
    public static void main(String[] args) {
        SpringApplication.run(LivrosApplication.class, args);
    }
}