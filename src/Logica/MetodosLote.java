/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Datos.EstructuraLote;
import Datos.ObjLote;
import java.util.ArrayList;

/**
 *
 * @author alvar
 */
public class MetodosLote {

    private EstructuraLote almacen = new EstructuraLote();

    //--Siguiente id para un lote nuevo
    public int siguienteLote() {
        int resultado = 0;
        ArrayList<ObjLote> misLotes = almacen.listarLotes();
        for (int i = 0; i < misLotes.size(); i++) {
            resultado = misLotes.get(i).getId();
        }
        return resultado + 1;
    }

    //--Busca un lote y devuelve la posición o -1 si no existe
    public int buscarLote(int buscar) {
        int resultado = -1;
        ArrayList<ObjLote> misLotes = almacen.listarLotes();
        for (int i = 0; i < misLotes.size(); i++) {
            if (misLotes.get(i).getId() == buscar) {
                resultado = i;
            }
        }
        return resultado;
    }

    //--Convierte el área digitada a hectáreas según la medida del combo
    //--0 Hectáreas, 1 Metros cuadrados, 2 Manzanas
    public double convertirHectareas(double area, int tipoMedida) {
        double hectareas = area;
        if (tipoMedida == 1) {
            hectareas = area / 10000;   //--1 hectárea = 10 000 metros cuadrados
        }
        if (tipoMedida == 2) {
            hectareas = area * 0.7;     //--1 manzana = 0.7 hectáreas 
        }
        

        return hectareas;
    }
}
