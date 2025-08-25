/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Carro;
import Modelo.Motocicleta;
import Modelo.Vehiculo;
import javax.swing.JOptionPane;

/**
 *
 * @author ncp19
 */
public class Controlador {
    
    private Modelo.Vehiculo objVehiculo;
    public void guardarVehiculo(String opcionVehiculo, String marca, int cilindraje, String modelo,String tipoUso, long avaluo, int anoFab){
        
        if (validarTipoVehiculo(opcionVehiculo)){
            Carro objCarro= new Carro();
            objCarro.setMarca(marca);
            objCarro.setModelo(modelo);
            objCarro.setAnoFabricacion(anoFab);
            objCarro.setAvaluo(avaluo);
            objCarro.setTipoUso(tipoUso);
            objCarro.setCilindraje(cilindraje);
            objVehiculo= objCarro;
            System.out.println(objVehiculo);
        }
        else{
            Motocicleta objMoto= new Motocicleta();
            objMoto.setMarca(marca);
            objMoto.setModelo(modelo);
            objMoto.setAnoFabricacion(anoFab);
            objMoto.setAvaluo(avaluo);
            objMoto.setTipoUso(tipoUso);
            objMoto.setCilindraje(cilindraje);
            objVehiculo= objMoto;
            System.out.println(objVehiculo);
        }
    }
    
    public boolean validarTipoVehiculo(String v){
        return v != null && !v.isEmpty() && "Carro".equals(v);   
    }
    public Double calculoImpuestoFinal(){
        return objVehiculo.calcularImpuesto();
    }
    public Vehiculo getVehiculo() {
        return objVehiculo;
    }
    
    public void setObjVehiculo(Vehiculo objVehiculo) {
        this.objVehiculo = objVehiculo;
    }
    public void mostrarMensajeFinal() {
        JOptionPane.showMessageDialog(null, "Gracias por utilizar el programa");
}

}
