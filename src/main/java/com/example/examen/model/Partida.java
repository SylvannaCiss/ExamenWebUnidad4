package com.example.examen.model;
import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Partida {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    private Jugador jugador;
    private double apuesta;
    public enum EstadoPartida { CREADA, EN_JUEGO, FINALIZADA }

    //getters y setters 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public LocalDate getFecha() { return fecha;}
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public EstadoPartida getEstado() { return estado;}
    public void setEstado(EstadoPartida estado) { this.estado = estado; }

    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }

    public double getApuesta() { return apuesta;}
    public void setApuesta(double apuesta) { this.apuesta = apuesta;}

}
