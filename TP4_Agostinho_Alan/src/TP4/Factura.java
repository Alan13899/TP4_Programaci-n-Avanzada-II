/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author alan
 */
public class Factura {
    private static long nro;
    
    private Date fecha;
    private long nroFactura;
    private Character letra;
    private List<Item> Items = new ArrayList<Item>();
    private Cliente cliente;

    public Factura(Character letra, Cliente cliente) {
        this.fecha = new Date();               
        this.nroFactura = ++nro;          
        this.letra = letra;                    
        this.cliente = cliente;
    }

    public Date getFecha() {
        return fecha;
    }

   

    public long getNroFactura() {
        return nroFactura;
    }

    public char getLetra() {
        return letra;
    }

    public List<Item> getItems() {
        return Items;
    }

    public Cliente getCliente() {
        return cliente;
    }

   

    public void setNroFactura(int nroFactura) {
        this.nroFactura = nroFactura;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public void setItems(List<Item> Items) {
        this.Items = Items;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public void agregarItem(Articulo a, int cantidad){
        this.Items.add(new Item(cantidad, this, a));
    }
    
    public Double informarTotalPagar(){
        double total = 0.0;
        for (Item i : Items) total += i.getCantidad() * i.getArticulo().getPrecio();
        return total;
    }
}
