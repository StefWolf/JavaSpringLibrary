package com.example.library.controller;

import com.example.library.dto.LivroDTO;
import com.example.library.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ALUNO','PROFESSOR','ADM')")
    public List<LivroDTO> listar() {
        return livroService.listar();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PROFESSOR','ADM')")
    public LivroDTO atualizar(
            @PathVariable Long id,
            @RequestBody @Valid LivroDTO dto
    ) {
        return livroService.atualizar(id, dto);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADM')")
    public ResponseEntity<LivroDTO> criar(
            @RequestBody @Valid LivroDTO dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(livroService.criar(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADM')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }


    /**
     * ---------
     * Aqui temos que o Nivel 1 está em Listar(),
     * Aqui temos que o Nivel 2 está em Atualizar(),
     * e o Nivel 3 está em Criar() e Deletar()
     * ---------
     */
}