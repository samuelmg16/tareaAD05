package com.example.tareaAD04.controllers;

import com.example.tareaAD04.dto.CreateJugadorDTO;
import com.example.tareaAD04.dto.JugadorDTO;
import com.example.tareaAD04.dto.UpdateJugadorDTO;
import com.example.tareaAD04.model.Jugador;
import com.example.tareaAD04.services.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tekken/jugadores")
public class JugadorController {

    @Autowired
    JugadorService jugadorService;

    @GetMapping
    public ResponseEntity<List<JugadorDTO>> getAllJugadores() {
        List<JugadorDTO> jugadores = new ArrayList<>();

        jugadorService.findAll().forEach(jugador -> {
            JugadorDTO dto = jugadorService.convertToDTO(jugador);
            jugadores.add(dto);
        });

        return ResponseEntity.ok(jugadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JugadorDTO> getJugadorById(@PathVariable String id) {
        Optional<Jugador> jugadorOpt = jugadorService.findById(id);

        if (jugadorOpt.isPresent()) {
            JugadorDTO dto = jugadorService.convertToDTO(jugadorOpt.get());
            return ResponseEntity.ok(dto);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<JugadorDTO> createjugador(@RequestBody CreateJugadorDTO jugador) {

        Optional<Jugador> jugadorOpt = jugadorService.findByUsername(jugador.getUsername());
        if (jugadorOpt.isEmpty()){
            Jugador savedjugador = jugadorService.save(jugador);
            JugadorDTO dto = jugadorService.convertToDTO(savedjugador);
            return ResponseEntity.status(HttpStatus.CREATED).body(dto);
        }
        // Para el caso que se vaya a crear un jugador con el mismo nombre
        return ResponseEntity.status(409).build();

    }

    // Solo se cambia el rango y su main
    @PutMapping("/{id}")
    public ResponseEntity<JugadorDTO> updatejugador(@PathVariable String id, @RequestBody UpdateJugadorDTO updateJugador) {
        Optional<Jugador> jugadorOpt = jugadorService.findById(id);

        if (jugadorOpt.isPresent()) {
            Jugador jugador = jugadorOpt.get();
            jugador.setRango(updateJugador.getRango());
            jugador.setMainCharacter(updateJugador.getMainCharacter());
            Jugador updatedjugador = jugadorService.update(jugador);
            JugadorDTO dto = jugadorService.convertToDTO(updatedjugador);
            return ResponseEntity.ok(dto);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletejugador(@PathVariable String id) {
        Optional<Jugador> jugadorOpt = jugadorService.findById(id);

        if (jugadorOpt.isPresent()) {
            jugadorService.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
