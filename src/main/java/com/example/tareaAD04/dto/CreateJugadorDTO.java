package com.example.tareaAD04.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//Básicamente no se le pasa el ID
public class CreateJugadorDTO {
    private String username;
    private String rango;
    private String mainCharacter;
}
