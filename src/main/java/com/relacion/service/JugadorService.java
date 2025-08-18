package com.relacion.service;

import com.relacion.entity.Equipo;
import com.relacion.entity.Jugador;
import com.relacion.repository.EquipoRepository;
import com.relacion.repository.JugadorRepository;
import com.relacion.request.JugadorRequest;
import com.relacion.response.JugadorResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final EquipoRepository equipoRepository;

    public JugadorService(JugadorRepository jugadorRepository, EquipoRepository equipoRepository) {
        this.jugadorRepository = jugadorRepository;
        this.equipoRepository = equipoRepository;
    }

    public List<JugadorResponse> getAllJugadores() {
        return jugadorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public JugadorResponse getJugadorById(Long id) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        return mapToResponse(jugador);
    }

    public JugadorResponse createJugador(JugadorRequest request) {
        Jugador jugador = new Jugador();
        if(request.getEquipoId() != null){
            Equipo equipo = equipoRepository.findById(request.getEquipoId())
                    .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

            jugador.setEquipo(equipo);
        }
        jugador.setNombre(request.getNombre());


        Jugador saved = jugadorRepository.save(jugador);
        return mapToResponse(saved);
    }

    public void deleteJugador(Long id) {
        jugadorRepository.deleteById(id);
    }

    public JugadorResponse setearEquipo(Long jugadorId, Long equipoId){
        Jugador jugador = jugadorRepository.findById(jugadorId)
            .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        Equipo equipo = equipoRepository.findById(equipoId)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        jugador.setEquipo(equipo);

        Jugador jugadorUpdated = jugadorRepository.save(jugador);

        return mapToResponse(jugadorUpdated);
}

    // Mapeo manual entidad -> response
    private JugadorResponse mapToResponse(Jugador jugador) {
        return JugadorResponse.builder()
                .id(jugador.getId())
                .nombre(jugador.getNombre())
                .equipo(jugador.getEquipo() != null ? jugador.getEquipo().getNombre(): null)
                .build();
    }
}
