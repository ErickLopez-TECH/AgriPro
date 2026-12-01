/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author alvar
 */
public class ObjLote {

    private int id;
    private String nombre;
    private int idCultivo;  //--Cultivo sembrado en el lote
    private int tipoMedida; //--0 Hectáreas / 1 Metros cuadrados / 2 Manzanas
    private double area;    //--Valor digitado por el usuario
    private double hectareaje;//--Área convertida a hectáreas
    private String fechaSiembra;
    private int estado;         //--0 Inactivo / 1 Activo

    public ObjLote() {
    }

    public ObjLote(int id, String nombre, int idCultivo, int tipoMedida, double area, double hectareaje, String fechaSiembra, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.idCultivo = idCultivo;
        this.tipoMedida = tipoMedida;
        this.area = area;
        this.hectareaje = hectareaje;
        this.fechaSiembra = fechaSiembra;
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

    public int getTipoMedida() {
        return tipoMedida;
    }

    public void setTipoMedida(int tipoMedida) {
        this.tipoMedida = tipoMedida;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getHectareaje() {
        return hectareaje;
    }

    public void setHectareaje(double hectareaje) {
        this.hectareaje = hectareaje;
    }

    public String getFechaSiembra() {
        return fechaSiembra;
    }

    public void setFechaSiembra(String fechaSiembra) {
        this.fechaSiembra = fechaSiembra;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

}

