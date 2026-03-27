package com.example.tareaAD04.repositories;

import com.example.tareaAD04.model.Jugador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JugadorRepository extends MongoRepository<Jugador, String> {
    Optional<Jugador> findByUsernameIgnoreCase(String username);
}
