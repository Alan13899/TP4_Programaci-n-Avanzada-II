/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP4;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author alan
 */
public class Articulo {
    private String nombreArt;
    private double precio;
    

    public Articulo(String nombreArt, double precio) {
        this.nombreArt = nombreArt;
        this.precio = precio;
        
    }

    public String getNombreArt() {
        return nombreArt;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNombreArt(String nombreArt) {
        this.nombreArt = nombreArt;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public static void crearArticulo(List<Articulo> articulos){
       Scanner in = new Scanner(System.in);
        System.out.println("Ingrese el nombre del articulo: ");
        String nomAr = in.nextLine();
        System.out.println("Ingrese el precio del articulo: ");
        Double precio = in.nextDouble();
        in.nextLine();
        
        System.out.println("Seleccione el tipo de articulo que va a cargar: \n1- Electricidad \n2-Herramienta \n3-Generico");
        int tipo = in.nextInt();
        in.nextLine();
        
        switch(tipo){
            case 1:
                //Articulo Electricidad
                System.out.println("Ingrese la potencia maxima del articulo: ");
                Double potenciaMaxima = in.nextDouble();
                in.nextLine();
                System.out.println("El tipo de articulo, es industrial o domestico? \n1- Industrial \n2- Domestico \n3-Ninguno");
                int tipo_art = in.nextInt();
                    in.nextLine();
                    if (tipo_art == 1) {
                        // Crear articulo de Industrial
                            Double temperaturaMinima;
                            Double temperaturaMaxima;
                            System.out.println("Ingrese la temperatura minima del articulo: ");
                            temperaturaMinima = in.nextDouble();
                            in.nextLine();
                            System.out.println("Ingrese la temperatura maxima del articulo: ");
                            temperaturaMaxima = in.nextDouble();
                            in.nextLine();
                            Industrial industrial = new Industrial(temperaturaMinima,temperaturaMaxima,potenciaMaxima,nomAr, precio);
                            articulos.add(industrial);
                    }else if (tipo == 2) {
                        // Crear articulo de Domestico
                    }else if (tipo == 3) {
                        // Articulo de electricidad basico
                        Electricidad electricidad = new Electricidad(potenciaMaxima,nomAr,precio);
                        articulos.add(electricidad);
                        System.out.println("Articulo de Electricidad creado con exito.");
                    }
                break;
            case 2:
                // crear Herramientas
                System.out.println("Ingrese la descripcion del articulo: ");
                    String descripcion = in.nextLine();
                    Herramientas herramienta = new Herramientas(descripcion, nomAr, precio);
                    articulos.add(herramienta);
                    System.out.println("Articulo de Herramienta creado con exito!.");
                break;
            
            case 3:
            Articulo articulo = new Articulo(nomAr, precio);
            articulos.add(articulo);
            System.out.println("Articulo creado exitosamente.");    
            
            default:
                System.out.println("Articulo no valido.");
                break;
        }
    }
    
    public static void editarArticulo(List<Articulo> articulos){
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese el nombre del articulo a modificar: ");
        String nombreComp = in.nextLine();
          for (Articulo articulo : articulos) {
            if (articulo.getNombreArt().equals(nombreComp)) {
                System.out.println("Ingrese el nuevo nombre del articulo: ");
                String nuevoNombre = in.nextLine();
                articulo.setNombreArt(nuevoNombre);
                System.out.println("Ingrese el nuevo precio del articulo: ");
                Double nuevoPrecio = in.nextDouble();
                articulo.setPrecio(nuevoPrecio);
                if(articulo instanceof Electricidad) {
                    Electricidad e = (Electricidad) articulo;
                    System.out.println("Ingrese la nueva potencia maxima del articulo: ");
                    Double nuevaPotencia = in.nextDouble();
                    e.setPotenciaMaxima(nuevaPotencia);
                    if(articulo instanceof Industrial) {
                        Industrial i = (Industrial) articulo;
                        System.out.println("Ingrese la nueva temperatura minima del articulo: ");
                        Double nuevaTempMin = in.nextDouble();
                        i.setTemperaturaMinima(nuevaTempMin);
                        System.out.println("Ingrese la nueva temperatura maxima del articulo: ");
                        Double nuevaTempMax = in.nextDouble();
                        i.setTemperaturaMaxima(nuevaTempMax);
                    }
                }
            }else {
                System.out.println("Articulo no encontrado.");
            }
        }
    }
    
    public static void borrarArticulo(List<Articulo> articulos){
       Scanner in = new Scanner(System.in);
        System.out.println("Ingrese el nombre del articulo a eliminar: ");
        String nombreComp = in.nextLine();
        for (Articulo articulo : articulos) {
            if (articulo.getNombreArt().equals(nombreComp)) {
                articulos.remove(articulo);
                System.out.println("Articulo eliminado con exito.");
                break;
            }else {
                System.out.println("Articulo no encontrado.");
            }
        } 
    }
}
