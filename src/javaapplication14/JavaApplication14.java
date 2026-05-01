/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication14;

import java.util.Scanner;

/**
 *
 * @author yesse
 */
public class JavaApplication14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Controlador control = new Controlador();

        String rpta = "s";

        while (rpta.equalsIgnoreCase("s")) {

            System.out.println("Ingrese nombre:");
            String nombre = sc.nextLine();

            Trabajador t = new Trabajador(nombre);

            System.out.println("Tipo Documento (DNI/CE):");
            t.setTipoDocumento(sc.nextLine());

            System.out.println("Numero Documento:");
            t.setNumeroDocumento(sc.nextLine());

            System.out.println("Regimen (728/Locacion):");
            t.setRegimen(sc.nextLine());

            System.out.println("Tipo Pension:");
            t.setTipoPension(sc.nextLine());

            System.out.println("Sueldo:");
            t.setSueldo(Double.parseDouble(sc.nextLine()));

            System.out.println("Tiene hijos (true/false):");
            t.setTieneHijos(Boolean.parseBoolean(sc.nextLine()));

            System.out.println("Trabaja noche (true/false):");
            t.setTrabajoNoche(Boolean.parseBoolean(sc.nextLine()));

            control.agregar(t);

            System.out.println("Desea continuar (s/n):");
            rpta = sc.nextLine();
        }
        control.listar();
    } 
}
