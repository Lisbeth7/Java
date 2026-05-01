/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication14;

/**
 *
 * @author yesse
 */
public class Trabajador {
    private String nombre;
    private String tipoDocumento;
    private String numeroDocumento;
    private String regimen;
    private String tipoPension;
    private double sueldo;
    private boolean tieneHijos;
    private boolean trabajoNoche;
    
    public Trabajador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getTipoPension() {
        return tipoPension;
    }

    public void setTipoPension(String tipoPension) {
        this.tipoPension = tipoPension;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public boolean isTieneHijos() {
        return tieneHijos;
    }

    public void setTieneHijos(boolean tieneHijos) {
        this.tieneHijos = tieneHijos;
    }

    public boolean isTrabajoNoche() {
        return trabajoNoche;
    }

    public void setTrabajoNoche(boolean trabajoNoche) {
        this.trabajoNoche = trabajoNoche;
    }
    // CÁLCULO PENSIÓN
   public double calcularPension() {
    double porcentaje = 0;

    if (tipoPension.equalsIgnoreCase("AFP Integra")) {
        porcentaje = 0.121;
    } else if (tipoPension.equalsIgnoreCase("AFP Prima")) {
        porcentaje = 0.125;
    } else if (tipoPension.equalsIgnoreCase("AFP Habitat")) {
        porcentaje = 0.127;
    } else if (tipoPension.equalsIgnoreCase("ONP")) {
        porcentaje = 0.13;
    }
    return sueldo * porcentaje;
}

    // BONOS
    public double calcularBonos() {
        double bono = 0;
        if (regimen.equalsIgnoreCase("728")) {
            bono += 100;
        }
        if (tieneHijos) {
            bono += 50;
        }
        if (trabajoNoche) {
            bono += 80;
        }
        return bono;
    }

    // MOSTRAR
    public void verDatos() {
        double sueldoFinal = sueldo - calcularPension() + calcularBonos();

        System.out.println("DNI: " + this.numeroDocumento +
                " NOMBRE: " + this.nombre +
                " SUELDO FINAL: " + sueldoFinal);
    }
}

