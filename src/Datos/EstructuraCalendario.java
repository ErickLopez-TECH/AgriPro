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
public class EstructuraCalendario {
    static ArrayList<ObjCalendario> listaCalendario = new ArrayList<>();

    //Para mostrar los nombres del cultivo y de la aplicación en la tabla
    EstructuraCultivo almacenCulti = new EstructuraCultivo();
    EstructuraAplicacion almacenApli = new EstructuraAplicacion();
    EstructuraLote almacenLote = new EstructuraLote();

    //Constructor
    public EstructuraCalendario() {
    }

    //------------------------------------------Métodos de Trabajo------------------------------------------//
    //Insertar
    public void agregarCalendario(ObjCalendario miRegistro){
        listaCalendario.add(miRegistro);
    }

    //Borrar
    public void quitarCalendario(int indice){
        listaCalendario.remove(indice);
    }

    //Mostrar (la lista): devuelve una copia para no modificar la original por accidente
    public ArrayList<ObjCalendario> listarCalendario(){
        return new ArrayList<>(listaCalendario);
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
    
    //Busca el nombre del lote a partir de su id
    private String nombreLote(int idLote){
        String resultado = "No encontrado";
        ArrayList<ObjLote> misLotes = almacenLote.listarLotes();
        for (int i = 0; i < misLotes.size(); i++){
            if (misLotes.get(i).getId() == idLote){
                resultado = misLotes.get(i).getNombre();
                break;
            }
        }
        return resultado;
    }

    //Pone un cero adelante si el número tiene un solo dígito (5 pasa a 05)
    private String dosDigitos(int numero){
        String resultado = String.valueOf(numero);
        if (numero < 10){
            resultado = "0" + resultado;
        }
        return resultado;
    }

    //Arma el modelo de la tabla con TODOS los registros guardados
    public DefaultTableModel mostrarCalendario(){
        return mostrarCalendario(listarCalendario());
    }

    //Arma el modelo de la tabla con la lista que se le pase (sirve para mostrar un cálculo antes de guardarlo)
    public DefaultTableModel mostrarCalendario(ArrayList<ObjCalendario> lista){
        String[] titulos = {"Fecha", "Lote", "Cultivo", "Aplicación"};

        DefaultTableModel modelo = new DefaultTableModel(titulos, 0);

        for (int i = 0; i < lista.size(); i++){
            ObjCalendario registro = lista.get(i);

            String[] fila = {
                dosDigitos(registro.getDia()) + "/" + dosDigitos(registro.getMes()) + "/" + registro.getAnio(),
                nombreLote(registro.getIdLote()),
                nombreCultivo(registro.getIdCultivo()),
                nombreAplicacion(registro.getIdAplicacion())
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}
