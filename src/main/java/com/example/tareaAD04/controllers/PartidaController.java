package com.example.tareaAD04.controllers;

import com.example.tareaAD04.dto.CreatePartidaDTO;
import com.example.tareaAD04.dto.PartidaDTO;
import com.example.tareaAD04.dto.UpdatePartidaDTO;
import com.example.tareaAD04.model.Partida;
import com.example.tareaAD04.model.Ronda;
import com.example.tareaAD04.services.PartidaService;
import jakarta.servlet.http.Part;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("tekken/partidas")
public class PartidaController {

    @Autowired
    PartidaService partidaService;

    @GetMapping
    public ResponseEntity<List<PartidaDTO>> getAllPartidas() {
        List<PartidaDTO> partidas = partidaService.findAll();
        return ResponseEntity.ok(partidas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartidaDTO> getPartidaById(@PathVariable String id) {
        Optional<Partida> partidaOpt = partidaService.findById(id);

        return partidaOpt
                .map(partida -> ResponseEntity.ok(partidaService.convertToDTO(partida)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PartidaDTO> createPartida(@RequestBody CreatePartidaDTO createPartida) {

        if (createPartida.getJugador1Username() == null || createPartida.getJugador2Username() == null
            || createPartida.getEscenario() == null || createPartida.getGanadorUsername() == null ||
                (!createPartida.getGanadorUsername().equalsIgnoreCase(createPartida.getJugador1Username()) &&
                        !createPartida.getGanadorUsername().equalsIgnoreCase(createPartida.getJugador2Username()))) {
            return ResponseEntity.badRequest().build();
        }

        PartidaDTO savedPartida = partidaService.save(createPartida);

        if (savedPartida == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPartida);
    }

    // Lo único que se podrá cambiar de una partida será el ganador y escenario
    // No queremos que los jugadores que han jugado la partida se puedan cambiar, tan solo el ganador en caso de error
    @PutMapping("/{id}")
    public ResponseEntity<PartidaDTO> updatePartida(@PathVariable String id, @RequestBody UpdatePartidaDTO partida) {
        PartidaDTO updatedPartida = partidaService.update(id, partida);

        if (updatedPartida == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedPartida);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePartida(@PathVariable String id) {
        Optional<Partida> partidaOpt = partidaService.findById(id);

        if (partidaOpt.isPresent()) {
            partidaService.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{partidaId}/rondas")
    public ResponseEntity<Void> addRonda(@PathVariable String partidaId, @RequestBody Ronda ronda) {
        Boolean resultado = partidaService.addRonda(partidaId, ronda);

        if (resultado == null){
            return ResponseEntity.status(409).build();
        }

        if (resultado) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{partidaId}/rondas/{numeroRonda}")
    public ResponseEntity<Void> removeRonda(@PathVariable String partidaId, @PathVariable int numeroRonda) {
        boolean resultado = partidaService.removeRonda(partidaId, numeroRonda);

        if (resultado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/jugador/{jugadorId}")
    public ResponseEntity<List<PartidaDTO>> getPartidasByJugador(@PathVariable String jugadorId) {
        List<PartidaDTO> partidas = partidaService.findByJugador(jugadorId);
        return ResponseEntity.ok(partidas);
    }
}
