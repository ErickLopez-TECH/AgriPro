/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author alvar
 */
public class ObjConsumo {

    private String cultivo;
    private String agroquimico;
    private double cantidad;

    public ObjConsumo() {
    }

    public ObjConsumo(String cultivo, String agroquimico, double cantidad) {
        this.cultivo = cultivo;
        this.agroquimico = agroquimico;
        this.cantidad = cantidad;
    }

    public String getCultivo() {
        return cultivo;
    }

    public void setCultivo(String cultivo) {
        this.cultivo = cultivo;
    }

    public String getAgroquimico() {
        return agroquimico;
    }

    public void setAgroquimico(String agroquimico) {
        this.agroquimico = agroquimico;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    

}
