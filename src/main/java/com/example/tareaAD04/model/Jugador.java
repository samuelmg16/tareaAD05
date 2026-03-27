package com.example.tareaAD04.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "jugadores")
public class Jugador {

    @Id
    private String id;

    private String username;
    private String rango;
    private String mainCharacter;

    public Jugador(String username, String rango, String mainCharacter) {
        this.username = username;
        this.rango = rango;
        this.mainCharacter = mainCharacter;
    }
}
