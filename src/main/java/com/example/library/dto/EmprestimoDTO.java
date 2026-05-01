package com.example.library.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmprestimoDTO {

    private Long id;

    @NotNull(message = "Aluno é obrigatório")
    private Long usuarioId;

    @NotNull(message = "Livro é obrigatório")
    private Long livroId;

    private String nomeAluno;
    private String tituloLivro;

    @NotNull(message = "Data de empréstimo é obrigatória")
    private LocalDate dataEmprestimo;

    private LocalDate dataDevolucao;
}