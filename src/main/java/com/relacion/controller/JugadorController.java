package com.relacion.controller;

import com.relacion.request.JugadorRequest;
import com.relacion.response.JugadorResponse;
import com.relacion.service.JugadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @GetMapping
    public List<JugadorResponse> getAllJugadores() {
        return jugadorService.getAllJugadores();
    }

    @GetMapping("/{id}")
    public JugadorResponse getJugadorById(@PathVariable Long id) {
        return jugadorService.getJugadorById(id);
    }

    @PostMapping
    public JugadorResponse createJugador(@RequestBody JugadorRequest request) {
        return jugadorService.createJugador(request);
    }

    @DeleteMapping("/{id}")
    public void deleteJugador(@PathVariable Long id) {
        jugadorService.deleteJugador(id);
    }

    @PatchMapping("/{jugadorId}/equipo/{equipoId}")
    public JugadorResponse setearJugadores(@PathVariable Long jugadorId, @PathVariable Long equipoId){
        return jugadorService.setearEquipo(jugadorId, equipoId);
    }
}
