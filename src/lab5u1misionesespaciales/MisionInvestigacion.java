/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 *
 * @author adria
 */
public class MisionInvestigacion extends MisionEspacial{

    public MisionInvestigacion(String nombre, int duracionDias, double distanciaKm, String destino) {
        super(nombre, duracionDias, distanciaKm, destino);
    }

    @Override
    public double CalcularCostoOperacional() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void MostrarDetalles() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
