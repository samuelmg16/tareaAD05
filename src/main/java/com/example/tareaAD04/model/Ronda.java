package com.example.tareaAD04.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Ronda {
    private int numeroRonda;

    // Puede ganar el jugador 1 o jugador 2
    private int jugadorGanador;
}
