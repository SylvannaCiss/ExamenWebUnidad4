package com.example.examen.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.examen.model.Partida;
import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByJugadorId(Long jugadorId);
}
