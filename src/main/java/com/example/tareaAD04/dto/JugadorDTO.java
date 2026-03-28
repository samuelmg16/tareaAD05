package com.example.tareaAD04.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JugadorDTO {
    private String id;
    private String username;
    private String rango;
    private String mainCharacter;
    private String rutaFoto;
}
