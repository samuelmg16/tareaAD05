package com.example.tareaAD04.dto;

import com.example.tareaAD04.model.Ronda;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PartidaDTO {
    private String id;

    private String jugador1Username;
    private String jugador2Username;

    private String escenario;

    private String ganadorUsername;

    private List<Ronda> rondas;
}
