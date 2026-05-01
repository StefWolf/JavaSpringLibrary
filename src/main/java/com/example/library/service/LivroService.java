package com.example.library.service;

import com.example.library.dto.LivroDTO;
import com.example.library.model.Livro;
import com.example.library.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroDTO criar(LivroDTO dto) {
        Livro livro = Livro.builder()
                .titulo(dto.getTitulo())
                .autor(dto.getAutor())
                .disciplina(dto.getDisciplina())
                .anoEscolar(dto.getAnoEscolar())
                .disponivel(true)
                .build();

        return toDTO(livroRepository.save(livro));
    }

    public List<LivroDTO> listar() {
        return livroRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public LivroDTO buscarPorId(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

        return toDTO(livro);
    }

    public LivroDTO atualizar(Long id, LivroDTO dto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setDisciplina(dto.getDisciplina());
        livro.setAnoEscolar(dto.getAnoEscolar());

        return toDTO(livroRepository.save(livro));
    }

    public void deletar(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Livro não encontrado");
        }

        livroRepository.deleteById(id);
    }

    private LivroDTO toDTO(Livro livro) {
        LivroDTO dto = new LivroDTO();

        dto.setId(livro.getId());
        dto.setTitulo(livro.getTitulo());
        dto.setAutor(livro.getAutor());
        dto.setDisciplina(livro.getDisciplina());
        dto.setAnoEscolar(livro.getAnoEscolar());
        dto.setDisponivel(livro.getDisponivel());

        return dto;
    }
}