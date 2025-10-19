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
public class Interfaz_main {
    public static void main(String[] args){
        ServicioFactura serFac = new ServicioFactura();
        Scanner entrada = new Scanner(System.in);
        int opc, ban=0, o;
        
        
        System.out.println("Ingrese la opcion que desea realizar: "
                + "\n1- Crear, buscar, editar, eliminar un cliente \n2- Crear, buscar, editar y eliminar articulos"
                + "\n3- Crear una Factura \nDigite la opcion: ");
        opc = entrada.nextInt();
        
        while(ban == 0){
            switch(opc){
                case 1:
                   System.out.println("Ingrese la opcion que desea realizar: "
                        + "\n1- Crear cliente \n2- Buscar un cliente \n3- Editar Datos del cliente \n4- Eliminar cliente\n"
                        + "Digite la opcion: " );
                   o = entrada.nextInt();
                   menuClientes(o,entrada, serFac);
                   ban = 1;
                    break;
                
                case 2:
                    System.out.println("Ingrese la opcion que desea realizar: "
                        + "\n1- Crear Articulo \n2- Buscar un Articulo \n3- Editar Datos del Articulo \n4- Eliminar Articulo\n"
                        + "Digite la opcion: " );
                    o = entrada.nextInt();
                    menuArticulos(o,entrada,serFac);
                    ban = 1;
                    break;
                    
                case 3:
                    System.out.println("Se creara una Factura!");
                    crearFactura(entrada,serFac);
                    ban = 1;
                    break;
                    
                case 0: System.out.println("Salio."); ban = 1; break;
            }
        }
    }
    
    public static void menuClientes(int o, Scanner entrada, ServicioFactura serFac){
        
        
        switch(o){
            case 1:
                System.out.println("Se creara un cliente!");
                Cliente.crearCliente(serFac.getClientes());
                break;
                
            case 2:
                System.out.println("Se listara los clientes!");
                listarClientes(serFac.getClientes());
                break;
                
            case 3:
                System.out.println("Se editara un cliente!");
                Cliente.editarCliente(serFac.getClientes());
            
            case 4:
                System.out.println("Se borrara un cliente!");
                Cliente.eliminarCliente(serFac.getClientes());
                break;
                
            case 0: System.out.println("Salir"); break;
        }
        
    }
    public static void listarClientes(List<Cliente> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes cargados.");
            return;
        }
        System.out.println("DNI\t\tNombre y Apellido\tDireccion\tTelefono");
        for (Cliente c : clientes) {
            System.out.printf("%s\t%s\t%s\t%s%n",
                    c.getDni(), c.getNomYapCliente(),  c.getDireccion(), c.getTelefono());
        }
    }
    
    public static void menuArticulos(int o, Scanner entrada, ServicioFactura serFac){
        
        
        switch(o){
            case 1:
                System.out.println("Se creara un Articulo!");
                Articulo.crearArticulo(serFac.getCatalogo());
                break;
                
            case 2:
                System.out.println("Se listara los Articulos!");
                listarArticulos(serFac.getCatalogo());
                break;
                
            case 3:
                System.out.println("Se editara un Articulo!");
                Articulo.editarArticulo(serFac.getCatalogo());
            
            case 4:
                System.out.println("Se borrara un Articulo!");
                Articulo.borrarArticulo(serFac.getCatalogo());
                break;
                    
            case 0: System.out.println("Salir"); break;
        }
        
    }
    public static void listarArticulos(List<Articulo> catalogo) {
        if (catalogo.isEmpty()) {
            System.out.println("No hay articulos cargados.");
            return;
        }
        int idx = 0;
        System.out.println("#\tNombre\t\tTipo\t\tPrecio");
        for (Articulo a : catalogo) {
            System.out.printf("%d)\t%s\t\t%s\t\t%.2f%n",
                    idx++, a.getNombreArt(), tipoArticulo(a), a.getPrecio());
        }
    }
    public static String tipoArticulo(Articulo a) {
        if (a instanceof Industrial)   return "Elect./Industrial";
        if (a instanceof Electricidad) return "Elect./Domiciliaria";
        if (a instanceof Herramientas) return "Herramientas";
        return "Articulo";
    }
    
    private static void crearFactura(Scanner in,ServicioFactura svc) {
        if (svc.getClientes().isEmpty()) {
            System.out.println("No hay clientes. Cargalos en el menu Clientes.");
            return;
        }
        if (svc.getCatalogo().isEmpty()) {
            System.out.println("No hay articulos. Cargalos en el menu Articulos.");
            return;
        }

        listarClientes(svc.getClientes());
        System.out.print("DNI del cliente: ");
        String dni = in.nextLine().trim();

        System.out.print("Letra (A/B/C): ");
        char letra = in.nextLine().trim().toUpperCase().charAt(0);

        Factura f;
        try {
            f = svc.crearFactura(letra, dni);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        // Agregar items (elegir por indice para evitar errores de nombre)
        String seguir = " ";
        do {
            listarArticulos(svc.getCatalogo());
            System.out.print("Elegir # de articulo: ");
            int idx = leerEntero(in);
            if (idx < 0 || idx >= svc.getCatalogo().size()) {
                System.out.println("Indice invalido.");
                continue;
            }
            Articulo elegido = svc.getCatalogo().get(idx);

            System.out.print("Cantidad: ");
            int cant = leerEntero(in);
            try {
                svc.agregarItemAFactura(f, elegido.getNombreArt(), cant);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("¿Agregar otro item? (s/n): ");
            seguir = in.nextLine().trim().toLowerCase();
        } while (seguir.equals("s"));

        // Mostrar detalle
        System.out.println(svc.renderTablaFactura(f));
    }
    

   
    private static int leerEntero(Scanner in) {
        while (true) {
            try {
                String s = in.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }
    
    
}


