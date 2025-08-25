/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author ncp19
 */
public class Motocicleta extends Vehiculo {


    public Motocicleta() {
    }

    public Motocicleta(String marca, int anoFabricacion, String modelo, long avaluo, String tipoUso, int cilindraje) {
        super(marca, anoFabricacion, modelo, avaluo, tipoUso, cilindraje);
    }

    @Override
    public double calcularImpuesto() {
        if (this.getCilindraje() >125){
                return (this.getAvaluo()*1.5)/100;
            }
        else{
            JOptionPane.showMessageDialog(null, "No aplica impuesto");
            return 0.0;
            }
    }
    
}
