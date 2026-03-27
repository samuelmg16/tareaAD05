package com.example.tareaAD04.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "partidas")
public class Partida {

    @Id
    private String id;

    private String jugador1Id;
    private String jugador1Username;

    private String jugador2Id;
    private String jugador2Username;

    private String escenario;

    private String ganadorId;
    private String ganadorUsername;

    private List<Ronda> rondas;

    public Partida(
            String jugador1Id,
            String jugador1Username,
            String jugador2Id,
            String jugador2Username,
            String escenario,
            String ganadorId,
            String ganadorUsername
    ) {
        this.jugador1Id = jugador1Id;
        this.jugador1Username = jugador1Username;
        this.jugador2Id = jugador2Id;
        this.jugador2Username = jugador2Username;
        this.escenario = escenario;
        this.ganadorId = ganadorId;
        this.ganadorUsername = ganadorUsername;
    }
}
