package com.example.tareaAD04.services;

import com.example.tareaAD04.dto.CreateJugadorDTO;
import com.example.tareaAD04.dto.JugadorDTO;
import com.example.tareaAD04.model.Jugador;
import com.example.tareaAD04.repositories.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    public List<Jugador> findAll() { return jugadorRepository.findAll(); }

    public Optional<Jugador> findById(String id) { return jugadorRepository.findById(id);}

    public Optional<Jugador> findByUsername(String username) { return jugadorRepository.findByUsernameIgnoreCase(username);}

    public Jugador save(CreateJugadorDTO createJugador) {
        Jugador jugador = new Jugador(createJugador.getUsername(), createJugador.getRango(), createJugador.getMainCharacter(), null);
        return jugadorRepository.save(jugador);
    }

    public Jugador update(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    public void deleteById(String id) { jugadorRepository.deleteById(id);}

    public JugadorDTO convertToDTO(Jugador jugador) {
        JugadorDTO dto = new JugadorDTO();
        dto.setId(jugador.getId());
        dto.setUsername(jugador.getUsername());
        dto.setRango(jugador.getRango());
        dto.setMainCharacter(jugador.getMainCharacter());
        dto.setRutaFoto(jugador.getRutaFoto());
        return dto;
    }

    // Actualiza el campo rutaFoto del empleado (usado por el controlador tras guardar/borrar la foto)
    public Optional<Jugador> actualizarFoto(String id, String rutaFoto) {
        return jugadorRepository.findById(id).map(jugador -> {
            jugador.setRutaFoto(rutaFoto);
            return jugadorRepository.save(jugador);
        });
    }
}
