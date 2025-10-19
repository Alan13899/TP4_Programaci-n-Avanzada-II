/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author alan
 */
public class Cliente {
    private String nomYapCliente;
    private String dni;
    private String direccion;
    private String telefono;
    private List<Factura> facturas;

    public Cliente(String nomYapCliente, String dni, String direccion, String telefono, List<Factura> facturas) {
        this.nomYapCliente = nomYapCliente;
        this.dni = dni;
        this.direccion = direccion;
        this.telefono = telefono;
        this.facturas = new ArrayList<Factura>();
    }

    public String getNomYapCliente() {
        return nomYapCliente;
    }

    public List<Factura> getFacturas() {
        return facturas;
    }

    public String getDni() {
        return dni;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setNomYapCliente(String nomYapCliente) {
        this.nomYapCliente = nomYapCliente;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setFacturas(List<Factura> facturas) {
        this.facturas = facturas;
    }
    
    
    public static void crearCliente(List<Cliente> clientes){
        
        Scanner in = new Scanner(System.in);
        ServicioFactura service = new ServicioFactura();
        System.out.println("Ingrese el nombre y apellido: ");
        String nomYapCliente = in.nextLine();
        System.out.println("Ingrese el dni: ");
        String dni = in.nextLine();
        System.out.println("Ingrese su direccion: ");
        String direccion = in.nextLine();
        System.out.println("Ingrese su numero de telefono: ");
        String telefono = in.nextLine();
        
        Cliente cliente = new Cliente(nomYapCliente,dni,direccion,telefono,null);
        clientes.add(cliente);
        service.agregarCliente(cliente);
    }
    
    
    public static void editarCliente(List<Cliente> clientes){
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese el dni del cliente para actualizar sus datos: ");
        String dni_editar = in.nextLine();
        for(Cliente cliente: clientes){
            if(cliente.getDni().equals(dni_editar)){
                System.out.println("Ingrese el nombre y apellido: ");
                String nomYapCliente = in.nextLine();
                System.out.println("Ingrese el dni: ");
                String dni = in.nextLine();
                System.out.println("Ingrese su direccion: ");
                String direccion = in.nextLine();
                System.out.println("Ingrese su numero de telefono: ");
                String telefono = in.nextLine();
                
                cliente.setNomYapCliente(nomYapCliente);
                cliente.setDni(dni);
                cliente.setDireccion(direccion);
                cliente.setTelefono(telefono);
                
                System.out.println("El cliente se actualizo con exito!");
            }else System.out.println("El cliente no se encuentra en el sistema!");
        }
    }
    
    public static void eliminarCliente(List<Cliente> clientes){
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese el dni del cliente que se eliminara del sistema: ");
        String dni_borrar = in.nextLine();
        for(Cliente cliente: clientes){
            if(cliente.getDni().equals(dni_borrar)){
                clientes.remove(cliente);
                System.out.println("Cliente eliminado con exito!");
                break;
            }else System.out.println("El cliente no fue encontrado.");
        }
        
        
    }
    
}
