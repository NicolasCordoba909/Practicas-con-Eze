package com.relacion.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JugadorRequest {

    private String nombre;
    private Long equipoId;


}
