package com.example.library.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {
    private String token; //O JWT que será gerado para retornar ao usuario que quer entra / Versão com JWT
}