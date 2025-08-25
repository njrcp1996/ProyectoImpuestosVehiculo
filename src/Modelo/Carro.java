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
public class Carro extends Vehiculo {
   

    public Carro(String marca, int anoFabricacion, String modelo, long avaluo, String tipoUso, int cilindraje) {
        super(marca, anoFabricacion, modelo, avaluo, tipoUso, cilindraje);
    }
    
   
    public Carro() {
    }
    
    @Override
    public double calcularImpuesto(){
        if (this.getAvaluo()<= 54057000){
              System.out.println("hola entre al primero 1.5");
              System.out.println(((this.getAvaluo() *1.5)/100));
                return ((this.getAvaluo() *1.5)/100);
            }
        else if (this.getAvaluo() > 54057000 && this.getAvaluo() <=121625000){
            System.out.println("hola entre al segundo 2.5");
            System.out.println(((this.getAvaluo() *2.5)/100));
                return ((this.getAvaluo() *2.5)/100);
            }
        else{
            System.out.println("hola entre al tercero 3.5");
            System.out.println(((this.getAvaluo() *3.5)/100));
                return ((this.getAvaluo()*3.5)/100);
            }
    }
}
