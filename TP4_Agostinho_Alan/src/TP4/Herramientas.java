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
public class Herramientas extends Articulo{
    private String descripcion;

    public Herramientas(String descripcion, String nombreArt, double precio) {
        super(nombreArt, precio);
        this.descripcion = descripcion;
    }
    
    
}
