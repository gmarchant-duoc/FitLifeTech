package com.example.FitLifeTech.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rutina {
    private int id;
    private Usuario usuario;
    private int duracion;
    private String intensidad;
    private String tipoEntrenamiento;
    private String fechaPlanificacion;
    private String estado;
}
