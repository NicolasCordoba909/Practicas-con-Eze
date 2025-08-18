package com.relacion.controller;

import com.relacion.entity.Equipo;
import com.relacion.request.AddJugadoresRequest;
import com.relacion.request.EquipoRequest;
import com.relacion.request.JugadorRequest;
import com.relacion.response.EquipoResponse;
import com.relacion.response.JugadorResponse;
import com.relacion.service.EquipoService;
import com.relacion.entity.Jugador;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipos")
public class EquipoController {

    private final EquipoService equipoService;

    public EquipoController(EquipoService equipoService){
        this.equipoService = equipoService;
    }

    @GetMapping
    public List<EquipoResponse> getAllEquipos (){
        return equipoService.getAllEquipos();
    }

    @GetMapping("/{id}")
    public EquipoResponse getEquipoById (@PathVariable Long id){
        return equipoService.getEquipoById(id);
    }

    @PostMapping
    public EquipoResponse createEquipo (@RequestBody EquipoRequest equipo){
        return equipoService.createEquipo(equipo);
    }

    @DeleteMapping("/{id}")
    public void deleteEquipo (@PathVariable Long id){
        equipoService.deleteEquipo(id);
    }

    @GetMapping("/{id}/jugadores")
    public List<JugadorResponse> filtrarJugadores(@PathVariable Long id, @RequestParam String nombre){
        return equipoService.filtrarJugadoresPorNombre(id, nombre);
    }

    @PatchMapping("/{id}")
    public EquipoResponse setearEquipo(@PathVariable Long id, @RequestBody AddJugadoresRequest addJugadoresRequest){
        return equipoService.setearEquipo(id,addJugadoresRequest);
    }
}
