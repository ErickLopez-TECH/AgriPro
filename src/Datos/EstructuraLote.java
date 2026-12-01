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
public class EstructuraLote {

    //--Lista para almacenamiento de los lotes
    static ArrayList<ObjLote> listaLotes = new ArrayList<>();

    //--- Métodos de Trabajo LOTES
    //--Insertar
    public void agregarLote(ObjLote miLote) {
        listaLotes.add(miLote);
    }

    //--Modificar
    public void editarLote(int indice, ObjLote miLote) {
        listaLotes.set(indice, miLote);
    }

    //--Borrar
    public void quitarLote(int indice) {
        listaLotes.remove(indice);
    }

    //--Devolver la lista
    public ArrayList<ObjLote> listarLotes() {
        return new ArrayList<>(listaLotes);
    }

    //--Mostrar los lotes en la tabla
    public DefaultTableModel mostrarLotes() {
        String[] titulos = {"Id", "Nombre", "Cultivo", "Hectáreas", "Fecha Siembra", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(titulos, 0);

        //--Lista de cultivos para buscar el nombre de cada uno
        ArrayList<ObjCultivo> misCultivos = EstructuraCultivo.listarCultivo();

        for (int i = 0; i < listaLotes.size(); i++) {
            //--Buscar el nombre del cultivo del lote por su id
            String cultivo = "No Encontrado";
            for (int j = 0; j < misCultivos.size(); j++) {
                if (misCultivos.get(j).getId() == listaLotes.get(i).getIdCultivo()) {
                    cultivo = misCultivos.get(j).getNombreComer();
                }
            }

            //--Cambiar el estado de número a texto
            String estado = "Activo";
            if (listaLotes.get(i).getEstado() == 0) {
                estado = "Inactivo";
            }

            String[] fila = {
                String.valueOf(listaLotes.get(i).getId()),
                listaLotes.get(i).getNombre(),
                cultivo,
                String.valueOf(listaLotes.get(i).getHectareaje()),
                listaLotes.get(i).getFechaSiembra(),
                estado
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}
