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
import com.example.examen.DTO.RecargarSaldoDTO;
import com.example.examen.model.Jugador;
import com.example.examen.repository.JugadorRepository;
import com.example.examen.service.JugadorService;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {
    @Autowired private JugadorRepository repo;
    @Autowired private JugadorService service;

    @GetMapping
    public List<Jugador> getAll() { return repo.findAll(); }

    @PostMapping
    public Jugador crear(@RequestBody Jugador j) { return repo.save(j); }

    @PutMapping("/{id}/recargar")
    public Jugador recargar(@PathVariable Long id, @RequestBody RecargarSaldoDTO dto) {
        return service.recargarSaldo(id, dto.getMonto());
    }
}
