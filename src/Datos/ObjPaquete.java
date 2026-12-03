/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author jdavi
 */
public class ObjPaquete {
    private int id;             
    private String nombre;      
    private int idCultivo;      //cultivo al que pertenece el paquete
    private int idAplicacion;   //aplicación que se realiza
    private int diasSiembra;    //días después de la siembra en que se aplica
    private int estado;         //0 = Inactivo | 1 = Activo

    public ObjPaquete() {
    }

    public ObjPaquete(int id, String nombre, int idCultivo, int idAplicacion, int diasSiembra, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.idCultivo = idCultivo;
        this.idAplicacion = idAplicacion;
        this.diasSiembra = diasSiembra;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdCultivo() {
        return idCultivo;
    }

    public void setIdCultivo(int idCultivo) {
        this.idCultivo = idCultivo;
    }

    public int getIdAplicacion() {
        return idAplicacion;
    }

    public void setIdAplicacion(int idAplicacion) {
        this.idAplicacion = idAplicacion;
    }

    public int getDiasSiembra() {
        return diasSiembra;
    }

    public void setDiasSiembra(int diasSiembra) {
        this.diasSiembra = diasSiembra;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
}
