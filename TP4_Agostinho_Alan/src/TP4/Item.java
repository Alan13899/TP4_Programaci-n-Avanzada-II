/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP4;

/**
 *
 * @author alan
 */
public class Item {
    private Articulo articulo;
    private int cantidad;
    private Factura factura;

    public Item(int cantidad, Factura factura, Articulo articulo) {
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.factura = factura;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }
    
    
    
    
    
}
