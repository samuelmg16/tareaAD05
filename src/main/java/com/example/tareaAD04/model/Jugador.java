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
    private String rutaFoto;  // Nombre UUID del fichero de imagen en el servidor

    public Jugador(String username, String rango, String mainCharacter, String rutaFoto) {
        this.username = username;
        this.rango = rango;
        this.mainCharacter = mainCharacter;
        this.rutaFoto = rutaFoto;
    }
}
