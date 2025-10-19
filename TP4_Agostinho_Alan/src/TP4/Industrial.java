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
public class Industrial extends Electricidad{
    private double temperaturaMinima;
    private double temperaturaMaxima;

    public Industrial(double temperaturaMinima, double temperaturaMaxima, double potenciaMaxima, String nombreArt, double precio) {
        super(potenciaMaxima, nombreArt, precio);
        this.temperaturaMinima = temperaturaMinima;
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public void setTemperaturaMinima(double temperaturaMinima) {
        this.temperaturaMinima = temperaturaMinima;
    }

    public void setTemperaturaMaxima(double temperaturaMaxima) {
        this.temperaturaMaxima = temperaturaMaxima;
    }

    
    
}
