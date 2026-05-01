package com.example.library.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "livros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String autor;

    @Column(nullable = false)
    private String disciplina;

    @Column(nullable = false)
    private Integer anoEscolar;

    @Column(nullable = false)
    private Boolean disponivel;

    // Relacionamento com empréstimos
    @OneToMany(mappedBy = "livro")
    private List<Emprestimo> emprestimos;
}