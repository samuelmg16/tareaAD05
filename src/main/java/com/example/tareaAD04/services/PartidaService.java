package com.example.tareaAD04.services;

import com.example.tareaAD04.dto.CreatePartidaDTO;
import com.example.tareaAD04.dto.PartidaDTO;
import com.example.tareaAD04.dto.UpdatePartidaDTO;
import com.example.tareaAD04.model.Jugador;
import com.example.tareaAD04.model.Partida;
import com.example.tareaAD04.model.Ronda;
import com.example.tareaAD04.repositories.JugadorRepository;
import com.example.tareaAD04.repositories.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PartidaService {

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private JugadorRepository jugadorRepository;

    public List<PartidaDTO> findAll() {
        List<Partida> partidas = partidaRepository.findAll();
        List<PartidaDTO> partidasDTO = new ArrayList<>();

        partidas.forEach(partida -> {
            partidasDTO.add(convertToDTO(partida));
        });

        return partidasDTO;
    }

    public PartidaDTO convertToDTO(Partida partida) {
        PartidaDTO dto = new PartidaDTO();
        dto.setId(partida.getId());
        dto.setJugador1Username(partida.getJugador1Username());
        dto.setJugador2Username(partida.getJugador2Username());
        dto.setEscenario(partida.getEscenario());
        dto.setGanadorUsername(partida.getGanadorUsername());
        if(partida.getRondas() != null) {
            dto.setRondas(partida.getRondas());
        }else{
            //Si no existen rondas en la colección devolvemos un array vacío en lugar de null. Así en el Frontend simplemente se recorrerá el Array.
            dto.setRondas(new ArrayList<>());
        }

        return dto;
    }

    public PartidaDTO save(CreatePartidaDTO createPartida) {
        Optional<Jugador> jugador1Opt = jugadorRepository.findByUsernameIgnoreCase(createPartida.getJugador1Username());
        Optional<Jugador> jugador2Opt = jugadorRepository.findByUsernameIgnoreCase(createPartida.getJugador2Username());
        Optional<Jugador> ganadorOpt = jugadorRepository.findByUsernameIgnoreCase(createPartida.getGanadorUsername());


        if (jugador1Opt.isPresent() && jugador2Opt.isPresent() && ganadorOpt.isPresent()) {
            Jugador jugador1 = jugador1Opt.get();
            Jugador jugador2 = jugador2Opt.get();
            Jugador ganador = ganadorOpt.get();

            // Ganador debe ser uno de los dos jugadores, y los dos jugadores no pueden ser el mismo
            if ((ganador.getUsername().equalsIgnoreCase(jugador1.getUsername()) || ganador.getUsername().equalsIgnoreCase(jugador2.getUsername()))
                && (!jugador1.getUsername().equalsIgnoreCase(jugador2.getUsername()))){
                Partida partida = new Partida(
                        jugador1.getId(),
                        jugador1.getUsername(),
                        jugador2.getId(),
                        jugador2.getUsername(),
                        createPartida.getEscenario(),
                        ganador.getId(),
                        ganador.getUsername()
                );
                Partida savedPartida = partidaRepository.save(partida);
                return convertToDTO(savedPartida);
            }

        }

        return null;
    }

    public PartidaDTO update(String id, UpdatePartidaDTO dto) {

        Optional<Partida> partidaOpt = partidaRepository.findById(id);
        Optional<Jugador> jugadorOpt = jugadorRepository.findByUsernameIgnoreCase(dto.getGanadorUsername());


        if (partidaOpt.isPresent() && jugadorOpt.isPresent()){
            String ganadorUsername = jugadorOpt.get().getUsername();
            String j1Username = partidaOpt.get().getJugador1Username();
            String j2Username = partidaOpt.get().getJugador2Username();

            if (ganadorUsername.equalsIgnoreCase(j1Username) || ganadorUsername.equalsIgnoreCase(j2Username)){
                Partida partida = partidaOpt.get();
                Jugador jugador = jugadorOpt.get();

                partida.setEscenario(dto.getEscenario());
                partida.setGanadorId(jugador.getId());
                partida.setGanadorUsername(jugador.getUsername());

                partidaRepository.save(partida);

                return convertToDTO(partida);
            }

        }

        return null;

    }

    public void deleteById(String id) {
        partidaRepository.deleteById(id);
    }

    // Partidas en las que ha participado el jugador (ya sea como jugador 1 o jugador 2)
    public List<PartidaDTO> findByJugador(String jugadorId) {
        Optional<Jugador> jugadorOpt = jugadorRepository.findById(jugadorId);

        if (jugadorOpt.isPresent()) {
            Jugador jugador = jugadorOpt.get();
            List<PartidaDTO> partidasDTO = new ArrayList<>();

            partidaRepository.findByJugador1IdOrJugador2Id(jugadorId, jugadorId).forEach(partida -> {
                partidasDTO.add(convertToDTO(partida));
            });
            return partidasDTO;
        }

        return List.of();
    }

    public Optional<Partida> findById(String id) {
        return partidaRepository.findById(id);
    }

    public Boolean addRonda(String rondaId, Ronda ronda) {
        Optional<Partida> partidaOpt = partidaRepository.findById(rondaId);

        if (partidaOpt.isPresent()) {
            Partida partida = partidaOpt.get();

            // Inicializar la lista si es null
            if (partida.getRondas() == null) {
                partida.setRondas(new ArrayList<>());
            }

            for (Ronda r : partida.getRondas()) {
                if (r.getNumeroRonda() == ronda.getNumeroRonda()) {
                    return null; // Ya existe ese numero de ronda
                }
            }

            partida.getRondas().add(ronda);
            partidaRepository.save(partida);
            return true;
        }

        return false;
    }

    public boolean removeRonda(String rondaId, int numeroRonda) {
        Optional<Partida> partidaOpt = partidaRepository.findById(rondaId);

        if (partidaOpt.isPresent()) {
            Partida partida = partidaOpt.get();

            if (partida.getRondas() != null) {
                boolean removed = partida.getRondas().removeIf(r -> r.getNumeroRonda() == numeroRonda);

                if (removed) {
                    partidaRepository.save(partida);
                    return true;
                }
            }
        }

        return false;
    }


}
