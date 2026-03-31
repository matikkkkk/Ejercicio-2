package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Prestamo {
    private int IdPrestamo;
    private int IdLibro;
    private String RunSolicitante;
    private String FechaSolicitud; 
    private String  FechaEntrega;
    private int CantidadDias;
    // private int multas = 0;





}
