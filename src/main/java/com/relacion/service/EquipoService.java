package com.relacion.service;

import com.relacion.entity.Equipo;
import com.relacion.repository.EquipoRepository;
import com.relacion.entity.Jugador;
import com.relacion.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;

    public EquipoService(EquipoRepository equipoRepository, JugadorRepository jugadorRepository){
        this.equipoRepository = equipoRepository;
        this.jugadorRepository = jugadorRepository;
    }

    public List<Equipo> getAllEquipos (){
        return equipoRepository.findAll();
    }

    public Equipo getEquipoById (Long id){
        return equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("equipo no encontrado"));
    }

    public Equipo createEquipo (Equipo equipo){
        return equipoRepository.save(equipo);
    }

    public void deleteEquipo (Long id){
        equipoRepository.deleteById(id);
    }

    public List<Jugador> filtrarJugadoresPorNombre(Long equipoId, String nombre) {
        return jugadorRepository.findAll().stream()
                .filter(j -> j.getEquipo().getId() == equipoId)
                .filter(j -> j.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }
}
