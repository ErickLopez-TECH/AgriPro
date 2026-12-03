/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jdavi
 */
public class EstructuraPaquete {
    static ArrayList<ObjPaquete> listaPaquetes = new ArrayList<>();

    //Para mostrar los nombres del cultivo y de la aplicación en la tabla
    EstructuraCultivo almacenCulti = new EstructuraCultivo();
    EstructuraAplicacion almacenApli = new EstructuraAplicacion();

    public EstructuraPaquete() {
    }

    //------------------------------------------Métodos de Trabajo (CRUD)------------------------------------------//
    //Insertar
    public void agregarPaquete(ObjPaquete miPaquete){
        listaPaquetes.add(miPaquete);
    }

    //Modificar
    public void editarPaquete(int indice, ObjPaquete miPaquete){
        listaPaquetes.set(indice, miPaquete);
    }

    //Borrar
    public void quitarPaquete(int indice){
        listaPaquetes.remove(indice);
    }

    //Mostrar (la lista), devuelve una copia para no modificar la original por accidente
    public ArrayList<ObjPaquete> listarPaquete(){
        return new ArrayList<>(listaPaquetes);
    }

    //Busca el nombre del cultivo a partir de su id
    private String nombreCultivo(int idCultivo){
        String resultado = "No encontrado";
        ArrayList<ObjCultivo> misCultivos = almacenCulti.listarCultivo();
        for (int i = 0; i < misCultivos.size(); i++){
            if (misCultivos.get(i).getId() == idCultivo){
                resultado = misCultivos.get(i).getNombreComer();
                break;
            }
        }
        return resultado;
    }

    //Busca el nombre de la aplicación a partir de su id
    private String nombreAplicacion(int idAplicacion){
        String resultado = "No encontrada";
        ArrayList<ObjAplicacion> misAplicaciones = almacenApli.listarAplicacion();
        for (int i = 0; i < misAplicaciones.size(); i++){
            if (misAplicaciones.get(i).getId() == idAplicacion){
                resultado = misAplicaciones.get(i).getNombre();
                break;
            }
        }
        return resultado;
    }

    //Arma el modelo de la tabla con valores legibles
    public DefaultTableModel mostrarPaquete(){
        String[] titulos = {"Identificación", "Nombre", "Cultivo", "Aplicación", "Días después de siembra", "Estado"};

        DefaultTableModel modelo = new DefaultTableModel(titulos, 0);

        for (int i = 0; i < listaPaquetes.size(); i++){
            //cambiar el estado de número a texto
            String estado = "";
            if (listaPaquetes.get(i).getEstado() == 0){
                estado = "Inactivo";
            } else{
                estado = "Activo";
            }

            String[] fila = {
                String.valueOf(listaPaquetes.get(i).getId()),
                listaPaquetes.get(i).getNombre(),
                nombreCultivo(listaPaquetes.get(i).getIdCultivo()),
                nombreAplicacion(listaPaquetes.get(i).getIdAplicacion()),
                String.valueOf(listaPaquetes.get(i).getDiasSiembra()),
                estado
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}
