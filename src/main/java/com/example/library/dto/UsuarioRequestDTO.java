package com.example.library.dto;

public record UsuarioRequestDTO(
    String nomeCompleto,
    String email,
    String senha,
    Integer roleId
) {}
