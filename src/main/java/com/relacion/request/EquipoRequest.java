package com.relacion.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipoRequest {

    private String nombre;
    private String estadio;
    private List<Long> jugadoresConId;


}
