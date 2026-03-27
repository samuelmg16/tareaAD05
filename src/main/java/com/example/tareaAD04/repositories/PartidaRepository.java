package com.example.tareaAD04.repositories;

import com.example.tareaAD04.model.Partida;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository extends MongoRepository<Partida, String> {
    List<Partida> findByJugador1IdOrJugador2Id(String jugador1Id, String jugador2Id);
}
