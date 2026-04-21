package com.example.examen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.examen.DTO.IniciarPartidaDTO;
import com.example.examen.model.Partida;
import com.example.examen.model.Tiro;
import com.example.examen.service.PartidaService;

@RestController
@RequestMapping("/partidas")
public class PartidaController {
    @Autowired private PartidaService service;

    @PostMapping("/iniciar")
    public Partida iniciar(@RequestBody IniciarPartidaDTO dto) {
        return service.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PostMapping("/{id}/tiro")
    public Tiro tiro(@PathVariable Long id) {
        return service.realizarTiro(id);
    }

    @PutMapping("/{id}/finalizar")
    public Partida finalizar(@PathVariable Long id) {
        return service.finalizarPartidaManual(id);
    }

    @GetMapping("/historial/{jugadorId}")
    public List<Partida> historial(@PathVariable Long jugadorId) {
        return service.obtenerHistorialPartidas(jugadorId);
    }
}
