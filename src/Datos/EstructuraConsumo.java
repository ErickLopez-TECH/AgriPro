/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author alvar
 */
public class EstructuraConsumo {

    //--ArrayList de almacenamiento del reporte
    static ArrayList<ObjConsumo> listaConsumo = new ArrayList<>();

    //--Constructor
    public EstructuraConsumo() {
    }

    //--Insertar
    public void agregarConsumo(ObjConsumo miConsumo) {
        listaConsumo.add(miConsumo);
    }

    //--Modificar
    public void editarConsumo(int indice, ObjConsumo miConsumo) {
        listaConsumo.set(indice, miConsumo);
    }

    //--Borrar
    public void quitarConsumo(int indice) {
        listaConsumo.remove(indice);
    }

    //--Devolver la lista
    public ArrayList<ObjConsumo> listarConsumo() {
        return new ArrayList<>(listaConsumo);
    }

    //--Muestra el reporte en la tabla
    public DefaultTableModel mostrarConsumo() {
        String[] titulos = {"Cultivo", "Agroquímico", "Cantidad"};
        DefaultTableModel modelo = new DefaultTableModel(titulos, 0);

        for (int i = 0; i < listaConsumo.size(); i++) {
            String[] fila = {
                listaConsumo.get(i).getCultivo(),
                listaConsumo.get(i).getAgroquimico(),
                String.valueOf(listaConsumo.get(i).getCantidad()) 
                    + " " + listaConsumo.get(i).getPresentacion()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}
