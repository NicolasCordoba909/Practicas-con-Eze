package com.relacion.service;

import com.relacion.entity.Equipo;
import com.relacion.entity.Jugador;
import com.relacion.repository.EquipoRepository;
import com.relacion.repository.JugadorRepository;
import com.relacion.request.AddJugadoresRequest;
import com.relacion.request.EquipoRequest;
import com.relacion.response.EquipoResponse;
import com.relacion.response.JugadorResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public List<EquipoResponse> getAllEquipos (){
        return equipoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EquipoResponse getEquipoById (Long id){
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
        return mapToResponse(equipo);
    }

    public EquipoResponse createEquipo (EquipoRequest request){
        Equipo equipo = Equipo.builder()
                .nombre(request.getNombre())
                .estadio(request.getEstadio())
                .build();

        // Asociar jugadores si vienen IDs
        if (request.getJugadoresConId() != null && !request.getJugadoresConId().isEmpty()) {
            List<Jugador> jugadores = jugadorRepository.findAllById(request.getJugadoresConId());
            jugadores.forEach(j -> j.setEquipo(equipo));
            equipo.setJugadores(jugadores);
        }

        Equipo saved = equipoRepository.save(equipo);
        return mapToResponse(saved);
    }

    public void deleteEquipo (Long id){
        equipoRepository.deleteById(id);
    }

    public List<JugadorResponse> filtrarJugadoresPorNombre(Long equipoId, String nombre) {
        return jugadorRepository.findAll().stream()
                .filter(j -> j.getEquipo() != null && j.getEquipo().getId() ==(equipoId))
                .filter(j -> j.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .map(j -> JugadorResponse.builder()
                        .id(j.getId())
                        .nombre(j.getNombre())
                        .equipo(j.getEquipo().getNombre())
                        .build())
                .collect(Collectors.toList());
    }

    public EquipoResponse setearEquipo(Long equipoId, AddJugadoresRequest addJugadoresRequest){
        Equipo equipo = equipoRepository.findById(equipoId)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        if (equipo.getJugadores() == null) {
            equipo.setJugadores(new ArrayList<>());
        }

        addJugadoresRequest.getJugadores().forEach(j -> {
            Jugador jugador = jugadorRepository.findById(j)
                    .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + j));
            equipo.getJugadores().add(jugador);
        });

        equipoRepository.save(equipo);

        return mapToResponse(equipo);
    }

    private EquipoResponse mapToResponse(Equipo equipo) {
        List<JugadorResponse> jugadores = equipo.getJugadores() != null
                ? equipo.getJugadores().stream()
                .map(j -> JugadorResponse.builder()
                        .id(j.getId())
                        .nombre(j.getNombre())
                        .equipo(equipo.getNombre())
                        .build())
                .collect(Collectors.toList())
                : List.of();

        return EquipoResponse.builder()
                .id(equipo.getId())
                .nombre(equipo.getNombre())
                .estadio(equipo.getEstadio())
                .jugadores(jugadores)
                .build();
    }
}
