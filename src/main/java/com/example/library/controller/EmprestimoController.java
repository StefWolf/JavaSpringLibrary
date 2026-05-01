package com.example.library.controller;

import com.example.library.dto.EmprestimoDTO;
import com.example.library.service.EmprestimoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
@RequiredArgsConstructor
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ALUNO','PROFESSOR','ADM')")
    public List<EmprestimoDTO> listar() {
        return emprestimoService.listar();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ALUNO','ADM')")
    public ResponseEntity<EmprestimoDTO> criar(
            @RequestBody @Valid EmprestimoDTO dto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(emprestimoService.criar(dto));
    }

    @PutMapping("/{id}/devolver")
    @PreAuthorize("hasAnyRole('ALUNO','ADM')")
    public EmprestimoDTO devolver(@PathVariable Long id) {
        return emprestimoService.devolver(id);
    }
}