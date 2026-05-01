package com.example.library.service;

import com.example.library.dto.EmprestimoDTO;
import com.example.library.model.Emprestimo;
import com.example.library.model.Livro;
import com.example.library.model.Usuario;
import com.example.library.repository.EmprestimoRepository;
import com.example.library.repository.LivroRepository;
import com.example.library.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;

    public EmprestimoDTO criar(EmprestimoDTO dto) {
        Usuario aluno = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));

        Livro livro = livroRepository.findById(dto.getLivroId())
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

        if (Boolean.FALSE.equals(livro.getDisponivel())) {
            throw new IllegalStateException("Livro não está disponível para empréstimo");
        }

        Emprestimo emprestimo = Emprestimo.builder()
                .aluno(aluno)
                .livro(livro)
                .dataEmprestimo(
                        dto.getDataEmprestimo() != null
                                ? dto.getDataEmprestimo()
                                : LocalDate.now()
                )
                .dataDevolucao(null)
                .build();

        livro.setDisponivel(false);
        livroRepository.save(livro);

        return toDTO(emprestimoRepository.save(emprestimo));
    }

    public List<EmprestimoDTO> listar() {
        return emprestimoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public EmprestimoDTO devolver(Long id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Empréstimo não encontrado"));

        emprestimo.setDataDevolucao(LocalDate.now());

        Livro livro = emprestimo.getLivro();
        livro.setDisponivel(true);
        livroRepository.save(livro);

        return toDTO(emprestimoRepository.save(emprestimo));
    }

    private EmprestimoDTO toDTO(Emprestimo emprestimo) {
        EmprestimoDTO dto = new EmprestimoDTO();

        dto.setId(emprestimo.getId());
        dto.setUsuarioId(emprestimo.getAluno().getId());
        dto.setLivroId(emprestimo.getLivro().getId());
        dto.setNomeAluno(emprestimo.getAluno().getNomeCompleto());
        dto.setTituloLivro(emprestimo.getLivro().getTitulo());
        dto.setDataEmprestimo(emprestimo.getDataEmprestimo());
        dto.setDataDevolucao(emprestimo.getDataDevolucao());

        return dto;
    }
}