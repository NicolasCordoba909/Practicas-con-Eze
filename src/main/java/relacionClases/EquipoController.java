package relacionClases;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public Optional<Equipo> getEquipoById (@PathVariable Long id){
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
