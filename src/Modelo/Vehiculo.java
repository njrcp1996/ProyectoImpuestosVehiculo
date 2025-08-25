/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author ncp19
 */
public abstract class Vehiculo {
    
     public abstract double calcularImpuesto();
     private  String marca ;
     private int anoFabricacion;
     private String modelo;
     private long avaluo;
     private String tipoUso;
     int cilindraje;

    public Vehiculo(String marca, int anoFabricacion, String modelo, long avaluo, String tipoUso, int cilindraje) {
        this.marca = marca;
        this.anoFabricacion = anoFabricacion;
        this.modelo = modelo;
        this.avaluo = avaluo;
        this.tipoUso = tipoUso;
        this.cilindraje = cilindraje;
    }
    
    
    public Vehiculo() {
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnoFabricacion() {
        return anoFabricacion;
    }

    public void setAnoFabricacion(int anoFabricacion) {
        this.anoFabricacion = anoFabricacion;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getAvaluo() {
        return avaluo;
    }

    public void setAvaluo(long avaluo) {
        this.avaluo = avaluo;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
    }

    
    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }
    
   @Override
    public String toString() {
        return "Marca: " + marca +
           "\nModelo: " + modelo +
           "\nAnio: " + anoFabricacion +
           "\nAvaluo: " + String.format("%d", avaluo) +
           "\nTipo de uso: " + tipoUso +
           "\nCilindraje: " + cilindraje;
    }
}
