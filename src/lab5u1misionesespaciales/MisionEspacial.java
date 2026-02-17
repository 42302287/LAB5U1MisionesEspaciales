/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 *
 * @author adria
 */
public abstract class MisionEspacial {

    private String nombre;
    private int duracionDias;
    private double distanciaKm;
    private String destino;

    public MisionEspacial(String nombre, int duracionDias, double distanciaKm, String destino) {
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.distanciaKm = distanciaKm;
        this.destino = destino;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the duracionDias
     */
    public int getDuracionDias() {
        return duracionDias;
    }

    /**
     * @param duracionDias the duracionDias to set
     */
    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    /**
     * @return the distanciaKm
     */
    public double getDistanciaKm() {
        return distanciaKm;
    }

    /**
     * @param distanciaKm the distanciaKm to set
     */
    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    /**
     * @return the destino
     */
    public String getDestino() {
        return destino;
    }

    /**
     * @param destino the destino to set
     */
    public void setDestino(String destino) {
        this.destino = destino;
    }

    public abstract double CalcularCostoOperacional();
    public abstract void MostrarDetalles();
    public void IniciarMision(){
         System.out.println("La mision: " + getNombre());
        System.out.println(" ha iniciado");
    }
    
    public void FinalizarMision(){
        System.out.println("La mision: " + getNombre());
        System.out.println(" ha finalizado");
    }
    
}
