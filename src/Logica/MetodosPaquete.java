/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Datos.EstructuraAplicacion;
import Datos.EstructuraPaquete;
import Datos.ObjAplicacion;
import Datos.ObjCultivo;
import Datos.ObjPaquete;
import java.util.ArrayList;

/**
 *
 * @author jdavi
 */
public class MetodosPaquete {
    EstructuraPaquete almacen = new EstructuraPaquete();
    EstructuraAplicacion almacenApli = new EstructuraAplicacion();
    MetodosCultivo misCultivos = new MetodosCultivo();

    public int siguientePaquete(){
        int resultado = 0;
        ArrayList<ObjPaquete> misPaquetes = almacen.listarPaquete();
        for (int i = 0; i < misPaquetes.size(); i++){
            //extrae el último id que hay en la lista
            resultado = misPaquetes.get(i).getId();
        }
        return resultado + 1;
    }

    //busca por id y devuelve la posicion en la lista (-1 si no existe). Sirve para editar y quitar
    public int buscarPaquete(int buscar){
        int resultado = -1;
        ArrayList<ObjPaquete> misPaquetes = almacen.listarPaquete();
        for (int i = 0; i < misPaquetes.size(); i++){
            if (misPaquetes.get(i).getId() == buscar){
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //busca por id y devuelve el objeto
    public ObjPaquete buscarObjPaquete(int buscar){
        ObjPaquete miPaquete = null;
        ArrayList<ObjPaquete> misPaquetes = almacen.listarPaquete();
        for (int i = 0; i < misPaquetes.size(); i++){
            if (misPaquetes.get(i).getId() == buscar){
                miPaquete = misPaquetes.get(i);
                break;
            }
        }
        return miPaquete;
    }

    //devuelve solo los paquetes Activos de un cultivo (lo usa el Calendario)
    public ArrayList<ObjPaquete> listarPaquetesActivos(int idCultivo){
        ArrayList<ObjPaquete> activos = new ArrayList<>();
        ArrayList<ObjPaquete> misPaquetes = almacen.listarPaquete();
        for (int i = 0; i < misPaquetes.size(); i++){
            if (misPaquetes.get(i).getIdCultivo() == idCultivo && misPaquetes.get(i).getEstado() == 1){
                activos.add(misPaquetes.get(i));
            }
        }
        return activos;
    }

    //devuelve solo las aplicaciones Activas
    public ArrayList<ObjAplicacion> listarAplicacionesActivas(){
        ArrayList<ObjAplicacion> activas = new ArrayList<>();
        ArrayList<ObjAplicacion> misAplicaciones = almacenApli.listarAplicacion();
        for (int i = 0; i < misAplicaciones.size(); i++){
            if (misAplicaciones.get(i).getEstado() == 0){ //en Aplicaciones: 0 = Activo | 1 = Inactivo
                activas.add(misAplicaciones.get(i));
            }
        }
        return activas;
    }

    //revisa que el id corresponda a un cultivo Activo
    private boolean cultivoActivo(int idCultivo){
        boolean activo = false;
        ArrayList<ObjCultivo> activos = misCultivos.listarCultivosActivos();
        for (int i = 0; i < activos.size(); i++){
            if (activos.get(i).getId() == idCultivo){
                activo = true;
                break;
            }
        }
        return activo;
    }

    //revisa que el id corresponda a una aplicación Activa
    private boolean aplicacionActiva(int idAplicacion){
        boolean activa = false;
        ArrayList<ObjAplicacion> activas = listarAplicacionesActivas();
        for (int i = 0; i < activas.size(); i++){
            if (activas.get(i).getId() == idAplicacion){
                activa = true;
                break;
            }
        }
        return activa;
    }

    //revisa que el texto tenga solo dígitos, quita del 0 al 9 y no debe sobrar nada
    private boolean soloNumeros(String texto){
        String resto = texto;
        for (int i = 0; i <= 9; i++){
            resto = resto.replace(String.valueOf(i), "");
        }
        return resto.equals("");
    }

    //Valida los datos, devuelve "" si todo está bien, o el mensaje del primer error encontrado
    //(idCultivo e idAplicacion llegan en -1 si no hay nada seleccionado)
    public String validarPaquete(String nombre, int idCultivo, int idAplicacion, String dias){
        String error = "";
        if (nombre.equals("")){
            error = "Digite el nombre del paquete";
        } else if (!nombre.replace(",", "").replace(":", "").equals(nombre)){
            error = "El nombre no puede llevar comas ni dos puntos";
        } else if (!cultivoActivo(idCultivo)){
            error = "Seleccione un cultivo activo";
        } else if (!aplicacionActiva(idAplicacion)){
            error = "Seleccione una aplicación activa";
        } else if (dias.equals("")){
            error = "Digite los días después de la siembra";
        } else if (!soloNumeros(dias)){
            error = "Los días deben ser un número entero, sin signos ni decimales";
        } else if (dias.length() > 4 || Integer.parseInt(dias) <= 0){
            error = "Los días deben ser un número entre 1 y 9999";
        }
        return error;
    }
}
