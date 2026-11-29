/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author jdavi
 */
public class ObjCalendario {
    private int id;
    private int dia;            //fecha de la aplicación: día
    private int mes;            //fecha de la aplicación: mes
    private int anio;           //fecha de la aplicación: año
    private int idLote;         //lote donde se aplica
    private int idCultivo;      //cultivo del lote
    private int idAplicacion;   //aplicación que se realiza

    public ObjCalendario() {
    }

    public ObjCalendario(int id, int dia, int mes, int anio, int idLote, int idCultivo, int idAplicacion) {
        this.id = id;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.idLote = idLote;
        this.idCultivo = idCultivo;
        this.idAplicacion = idAplicacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getIdLote() {
        return idLote;
    }

    public void setIdLote(int idLote) {
        this.idLote = idLote;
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
    
    
}
