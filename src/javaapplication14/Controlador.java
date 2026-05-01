/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication14;

import java.util.ArrayList;

/**
 *
 * @author yesse
 */
public class Controlador {
   ArrayList<Trabajador> lista = new ArrayList();

    public void agregar(Trabajador nuevo) {
            for (Trabajador t : lista) {
            if (t.getNumeroDocumento().equals(nuevo.getNumeroDocumento())) {
                System.out.println("Error: DNI ya registrado");
                return;
            }
        }
        if (!nuevo.getNumeroDocumento().matches("\\d+")) {
            System.out.println("Error: el DNI solo debe contener números");
            return;
        }
        if (nuevo.getTipoDocumento().equalsIgnoreCase("DNI") &&
                nuevo.getNumeroDocumento().length() != 8) {

            System.out.println("Error: DNI debe tener 8 dígitos");
            return;
        }
        if (nuevo.getTipoDocumento().equalsIgnoreCase("CE") &&
                nuevo.getNumeroDocumento().length() != 11) {

            System.out.println("Error: CE debe tener 11 dígitos");
            return;
        }
        lista.add(nuevo);
    }

    public void listar() {
        System.out.println("Lista de trabajadores:");

        if (lista.isEmpty()) {
            System.out.println("La lista está vacía");
            return;
        }

        for (Trabajador t : lista) {
            t.verDatos();
        }
        
         System.out.println("Lisbeth");
    }
}
