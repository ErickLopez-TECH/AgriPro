/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Datos.EstructuraAgroquimico;
import Datos.EstructuraAplicacion;
import Datos.EstructuraCalendario;
import Datos.EstructuraConsumo;
import Datos.EstructuraCultivo;
import Datos.EstructuraLote;
import Datos.ObjAplicacion;
import Datos.ObjCalendario;
import Datos.ObjConsumo;
import java.util.ArrayList;

/**
 *
 * @author alvar
 */
public class MetodosConsumo {

    private EstructuraConsumo almacen = new EstructuraConsumo();
    private EstructuraCalendario almacenCalendario = new EstructuraCalendario();
    private EstructuraLote almacenLote = new EstructuraLote();
    private EstructuraCultivo almacenCultivo = new EstructuraCultivo();
    private EstructuraAplicacion almacenAplicacion = new EstructuraAplicacion();
    private MetodosLote metodosLote = new MetodosLote();
    private MetodosCultivo metodosCultivo = new MetodosCultivo();
    private MetodosAplicaciones metodosAplicacion = new MetodosAplicaciones();
    private EstructuraAgroquimico almacenAgro = new EstructuraAgroquimico();
    private MetodosAgroquimico metodosAgro = new MetodosAgroquimico();

    //--Convierte una fecha dd/MM/yyyy en un número para poder compararla
    public int convertirFecha(String fecha) {
        String[] segmento = fecha.split("/");
        int dia = Integer.parseInt(segmento[0]);
        int mes = Integer.parseInt(segmento[1]);
        int anio = Integer.parseInt(segmento[2]);
        return anio * 10000 + mes * 100 + dia;
    }

    //--Busca el cultivo y agroquímico en el reporte, devuelve la posición o -1
    public int buscarConsumo(String cultivo, String agroquimico) {
        int resultado = -1;
        ArrayList<ObjConsumo> misConsumos = almacen.listarConsumo();
        for (int i = 0; i < misConsumos.size(); i++) {
            if ((misConsumos.get(i).getCultivo().equals(cultivo))
                    && (misConsumos.get(i).getAgroquimico().equals(agroquimico))) {
                resultado = i;
            }
        }
        return resultado;
    }

    //--Borra el reporte anterior antes de hacer una consulta nueva
    public void limpiarConsumo() {
        ArrayList<ObjConsumo> misConsumos = almacen.listarConsumo();
        for (int i = 0; i < misConsumos.size(); i++) {
            almacen.quitarConsumo(0);
        }
    }

    //--Suma los agroquímicos de una aplicación al reporte
    //--Cantidad = dosis por hectárea x hectareaje del lote
    public void sumarAplicacion(ObjAplicacion miAplicacion, String cultivo, double hectareaje) {
        for (int i = 0; i < miAplicacion.getDetalle().size(); i++) {
            String[] segmento = miAplicacion.getDetalle().get(i).getProducto().split("=");
            String agroquimico = segmento[0];
            int idAgroquimico = Integer.parseInt(segmento[1]);

            //--Presentación del agroquímico (ml, gramos, litros) como lo digite el usuario
            String presentacion = "";
            int indiceAgro = metodosAgro.buscarAgroquimico(idAgroquimico);
            if (indiceAgro != -1) {
                presentacion = almacenAgro.listarAgroquimico().get(indiceAgro).getPresentacion();
            }

            double cantidad = miAplicacion.getDetalle().get(i).getDosisHectarea() * hectareaje;

            int indice = buscarConsumo(cultivo, agroquimico);
            if (indice == -1) {
                ObjConsumo miConsumo = new ObjConsumo(cultivo, agroquimico, cantidad, presentacion);
                almacen.agregarConsumo(miConsumo);
            } else {
                ObjConsumo miConsumo = almacen.listarConsumo().get(indice);
                miConsumo.setCantidad(miConsumo.getCantidad() + cantidad);
                almacen.editarConsumo(indice, miConsumo);
            }
        }
    }

    //--Calcula el consumo de agroquímicos entre dos fechas
    public void calcularConsumo(int desde, int hasta) {
        limpiarConsumo();
        ArrayList<ObjCalendario> miCalendario = almacenCalendario.listarCalendario();

        for (int i = 0; i < miCalendario.size(); i++) {
            int fecha = miCalendario.get(i).getAnio() * 10000
                    + miCalendario.get(i).getMes() * 100
                    + miCalendario.get(i).getDia();

            if (fecha >= desde && fecha <= hasta) {
                int indiceLote = metodosLote.buscarLote(miCalendario.get(i).getIdLote());
                int indiceCultivo = metodosCultivo.buscarCultivo(miCalendario.get(i).getIdCultivo());
                int indiceAplicacion = metodosAplicacion.buscarApliIndice(miCalendario.get(i).getIdAplicacion());

                if (indiceLote != -1 && indiceCultivo != -1 && indiceAplicacion != -1) {
                    double hectareaje = almacenLote.listarLotes().get(indiceLote).getHectareaje();
                    String cultivo = almacenCultivo.listarCultivo().get(indiceCultivo).getNombreComer();
                    ObjAplicacion miAplicacion = almacenAplicacion.listarAplicacion().get(indiceAplicacion);
                    sumarAplicacion(miAplicacion, cultivo, hectareaje);
                }
            }
        }
    }
}
