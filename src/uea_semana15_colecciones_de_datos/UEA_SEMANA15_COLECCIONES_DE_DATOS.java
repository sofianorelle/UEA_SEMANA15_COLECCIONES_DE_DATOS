/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uea_semana15_colecciones_de_datos;

import java.util.HashMap;

/**
 *
 * @author Angel
 */
public class UEA_SEMANA15_COLECCIONES_DE_DATOS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        HashMap<String,Double> inventario = new HashMap <> ();
        
        inventario.put("Martillo", 12.50);
        inventario.put("Alambre", 1.86);
        inventario.put("Pala", 8.20);
        
        System.out.println("--- PRODUCTOS EN FERRETERÍA ---");
        System.out.println();
        
        for (String producto : inventario.keySet()) {
            System.out.println("Producto: " + producto + " | Precio: $" + inventario.get(producto));
        }
        
        inventario.remove("Alambre");
        
        System.out.println("\nSe ha eliminado el Alambre.");
        
        System.out.println("\nInventario actualizado:");
        
        System.out.println();
        
        System.out.println(inventario);
        
        System.out.println();
       
    }
    
}
