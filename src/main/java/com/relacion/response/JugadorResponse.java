package com.relacion.response;

import com.relacion.entity.Equipo;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JugadorResponse {

    private long id;
    private String nombre;
    private String equipo;

}
