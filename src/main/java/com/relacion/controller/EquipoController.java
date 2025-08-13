package com.relacion.controller;

import com.relacion.entity.Equipo;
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
    public List<Equipo> getAllEquipos (){
        return equipoService.getAllEquipos();
    }

    @GetMapping("/{id}")
    public Equipo getEquipoById (@PathVariable Long id){
        return equipoService.getEquipoById(id);

    }

    @PostMapping
    public Equipo createEquipo (Equipo equipo){
        return equipoService.createEquipo(equipo);
    }

    @DeleteMapping("/{id}")
    public void deleteEquipo (@PathVariable Long id){
        equipoService.deleteEquipo(id);
    }

    @GetMapping("/{id}/jugadores")
    public List<Jugador> filtrarJugadores(@PathVariable Long id, @RequestParam String nombre){
        return equipoService.filtrarJugadoresPorNombre(id, nombre);
    }
}
