/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP4;

import java.util.List;

/**
 *
 * @author alan
 */
public class Electricidad extends Articulo{
    private double potenciaMaxima;

    public Electricidad(double potenciaMaxima, String nombreArt, double precio) {
        super(nombreArt, precio);
        this.potenciaMaxima = potenciaMaxima;
    }

    public void setPotenciaMaxima(double potenciaMaxima) {
        this.potenciaMaxima = potenciaMaxima;
    }

    

    
    
    
}
