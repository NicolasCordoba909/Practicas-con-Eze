package com.relacion.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddJugadoresRequest {

    private List<Long> jugadores;
}
