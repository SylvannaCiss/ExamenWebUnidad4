package com.example.examen.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.examen.model.Jugador;
import com.example.examen.repository.JugadorRepository;


    @Service
public class JugadorService {
    @Autowired private JugadorRepository repo;

    public Jugador recargarSaldo(Long jugadorId, double monto) {
        Jugador jugador = repo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        jugador.setSaldo(jugador.getSaldo() + monto);
        return repo.save(jugador);
    }
}
    

