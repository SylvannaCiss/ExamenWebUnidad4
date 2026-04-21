package com.example.examen.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.examen.model.Jugador;
import com.example.examen.model.Partida;
import com.example.examen.model.Tiro;
import com.example.examen.repository.JugadorRepository;
import com.example.examen.repository.PartidaRepository;
import com.example.examen.repository.TiroRepository;

@Service
public class PartidaService {
    @Autowired private PartidaRepository partidaRepo;
    @Autowired private JugadorRepository jugadorRepo;
    @Autowired private TiroRepository tiroRepo;

    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorRepo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo())
            throw new RuntimeException("El jugador no está activo");

        if (jugador.getSaldo() < apuesta)
            throw new RuntimeException("Saldo insuficiente");

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepo.save(jugador);

        
        Partida partida = new Partida();
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        partida.setFecha(LocalDate.now());
        partida.setEstado(Partida.EstadoPartida.EN_JUEGO);

        return partidaRepo.save(partida);
    }

   
    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepo.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() == Partida.EstadoPartida.FINALIZADA)
            throw new RuntimeException("La partida ya está finalizada");

       
        Random random = new Random();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        boolean esGanador = false;

        if (suma == 7 || suma == 11) {
            
            esGanador = true;
            partida.setEstado(Partida.EstadoPartida.FINALIZADA);
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + partida.getApuesta() * 2);
            jugadorRepo.save(jugador);
            partidaRepo.save(partida);

        } else if (suma == 2 || suma == 3 || suma == 12) {
            
            partida.setEstado(Partida.EstadoPartida.FINALIZADA);
            partidaRepo.save(partida);

        }
       
        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(esGanador);

        return tiroRepo.save(tiro);
    }

    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepo.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() == Partida.EstadoPartida.FINALIZADA)
            throw new RuntimeException("La partida ya está finalizada");

        partida.setEstado(Partida.EstadoPartida.FINALIZADA);
        return partidaRepo.save(partida);
    }

    public List<Partida> obtenerHistorialPartidas(Long jugadorId) {
        return partidaRepo.findByJugadorId(jugadorId);
    }
}
