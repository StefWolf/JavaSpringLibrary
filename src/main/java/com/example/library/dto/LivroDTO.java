package com.example.library.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroDTO {

    private Long id;

    @NotBlank(message = "Título é obrigatório")
    private String titulo;

    @NotBlank(message = "Autor é obrigatório")
    private String autor;

    @NotBlank(message = "Disciplina é obrigatória")
    private String disciplina;

    @NotNull(message = "Ano escolar é obrigatório")
    private Integer anoEscolar;

    private Boolean disponivel;
}