package com.example.tareaAD04.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreatePartidaDTO {
    private String jugador1Username;

    private String jugador2Username;

    private String escenario;

    private String ganadorUsername;
}
