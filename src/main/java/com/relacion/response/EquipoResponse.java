package com.relacion.response;

import com.relacion.entity.Jugador;
import lombok.*;


import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipoResponse {

    private long id;
    private String nombre;
    private List<JugadorResponse> jugadores;
    private String estadio;

}
