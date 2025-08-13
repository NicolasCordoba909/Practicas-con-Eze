package com.relacion.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "equipo")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "nombre")
    private String nombre;

    @OneToMany(mappedBy = "jugador")
    private List<Jugador> jugador;

    @Column(name = "estadio")
    private String estadio;

    public Equipo() {
    }

    public Equipo(long id, String nombre, List<Jugador> jugador, String estadio) {
        this.id = id;
        this.nombre = nombre;
        this.jugador = jugador;
        this.estadio = estadio;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Jugador> getJugador() {
        return jugador;
    }

    public void setJugador(List<Jugador> jugador) {
        this.jugador = jugador;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }
}
