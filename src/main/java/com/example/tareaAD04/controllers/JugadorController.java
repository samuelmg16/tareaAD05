package com.example.tareaAD04.controllers;

import com.example.tareaAD04.dto.CreateJugadorDTO;
import com.example.tareaAD04.dto.JugadorDTO;
import com.example.tareaAD04.dto.UpdateJugadorDTO;
import com.example.tareaAD04.model.Jugador;
import com.example.tareaAD04.services.JugadorService;
import com.example.tareaAD04.services.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tekken/jugadores")
public class JugadorController {

    @Autowired
    JugadorService jugadorService;

    @Autowired
    private StorageService storageService;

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

    // POST /tekken/jugadores/{id}/foto
    // En Postman: Body → form-data → key="file" (tipo File)
    @PostMapping("/{id}/foto")
    public ResponseEntity<JugadorDTO> subirFoto(
            @PathVariable String id,
            @RequestParam("file") MultipartFile foto) {
        return jugadorService.findById(id).map(jugador -> {
            // Si ya tenía foto, borrar la anterior del disco
            if (jugador.getRutaFoto() != null) {
                storageService.borrar(jugador.getRutaFoto());
            }
            String nombreGuardado = storageService.guardar(foto);
            // Actualizamos el nombre del fichero en la BD
            return ResponseEntity.ok(jugadorService.convertToDTO(jugadorService.actualizarFoto(id, nombreGuardado).get()));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // GET /tekken/jugadores/{id}/foto
    // Content-Disposition: inline → el navegador muestra la imagen directamente
    @GetMapping("/{id}/foto")
    public ResponseEntity<Resource> getFoto(@PathVariable String id) {
        return jugadorService.findById(id)
                .filter(e -> e.getRutaFoto() != null)
                .map(e -> {
                    Resource recurso = storageService.cargar(e.getRutaFoto());
                    // Detectamos el MediaType a partir del nombre del fichero
                    MediaType mediaType = MediaTypeFactory.getMediaType(recurso)
                            .orElse(MediaType.APPLICATION_OCTET_STREAM);
                    return ResponseEntity.ok()
                            .header(HttpHeaders.CONTENT_DISPOSITION,
                                    "inline; filename=\"" + recurso.getFilename() + "\"")
                            .contentType(mediaType)
                            .body(recurso);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /tekken/jugadores/{id}/foto
    @DeleteMapping("/{id}/foto")
    public ResponseEntity<Void> deleteFoto(@PathVariable String id) {
        return jugadorService.findById(id)
                .filter(e -> e.getRutaFoto() != null)
                .map(e -> {
                    storageService.borrar(e.getRutaFoto());
                    jugadorService.actualizarFoto(id, null);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/export/json")
    public ResponseEntity<List<JugadorDTO>> exportAllJugadores() {

        List<JugadorDTO> jugadores = new ArrayList<>();

        jugadorService.findAll().forEach(jugador -> {
            jugadores.add(jugadorService.convertToDTO(jugador));
        });

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"jugadores.json\"")
                .contentType(MediaType.APPLICATION_JSON)
                .body(jugadores);
    }

    @PostMapping("/import/json")
    public ResponseEntity<List<JugadorDTO>> importJugadores(
            @RequestParam("file") MultipartFile file) {

        try {
            ObjectMapper mapper = new ObjectMapper();

            List<CreateJugadorDTO> jugadores = Arrays.asList(
                    mapper.readValue(file.getInputStream(), CreateJugadorDTO[].class)
            );

            List<JugadorDTO> resultado = new ArrayList<>();

            for (CreateJugadorDTO dto : jugadores) {
                Optional<Jugador> jugadorOpt = jugadorService.findByUsername(dto.getUsername());
                if (jugadorOpt.isEmpty()){
                    Jugador savedjugador = jugadorService.save(dto);
                    resultado.add(jugadorService.convertToDTO(savedjugador));
                }
            }

            return ResponseEntity.status(HttpStatus.CREATED).body(resultado);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
