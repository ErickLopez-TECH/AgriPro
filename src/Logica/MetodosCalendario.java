/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//******CONTENIDO TEMPORAL (EN LO QUE SE HACE LOTES)*****************
package Logica;

import Datos.EstructuraAplicacion;
import Datos.EstructuraCalendario;
import Datos.EstructuraCultivo;
import Datos.ObjCalendario;
import Datos.ObjPaquete;
import java.util.ArrayList;
import Datos.EstructuraLote;
import Datos.ObjAplicacion;
import Datos.ObjCultivo;
import Datos.ObjLote;

/**
 *
 * @author jdavi
 */
public class MetodosCalendario {
    EstructuraCalendario almacen = new EstructuraCalendario();
    MetodosPaquete metodosPaque = new MetodosPaquete();
    EstructuraLote almacenLote = new EstructuraLote();
    EstructuraCultivo almacenCultivo = new EstructuraCultivo();
    EstructuraAplicacion almacenapli = new EstructuraAplicacion();

    public ObjAplicacion buscarApli(int id){
        ObjAplicacion miapli= null;
        
        ArrayList<ObjAplicacion> miLista = almacenapli.listarAplicacion();
        
        for (int i = 0; i < miLista.size(); i++) {
            if (miLista.get(i).getId() == id) {
            miapli = miLista.get(i);
            }
           
        }
        return miapli;
    }
    
    public ObjCultivo buscarCultivo(int id){
        ObjCultivo miCultivo= null;
        
        ArrayList<ObjCultivo> miLista = almacenCultivo.listarCultivo();
        
        for (int i = 0; i < miLista.size(); i++) {
            if (miLista.get(i).getId() == id) {
            miCultivo = miLista.get(i);
            }
           
        }
        return miCultivo;
    }
    
    public ObjLote buscarLote(int id){
        ObjLote miLote= null;
        
        ArrayList<ObjLote> miLista = almacenLote.listarLotes();
        
        for (int i = 0; i < miLista.size(); i++) {
            if (miLista.get(i).getId() == id) {
            miLote = miLista.get(i);
            }
           
        }
        return miLote;
    }
    //funcion para obtener el id del registro de calendario de manera automática
    public int siguienteCalendario(){
        int resultado = 0;
        ArrayList<ObjCalendario> miCalendario = almacen.listarCalendario();
        for (int i = 0; i < miCalendario.size(); i++){
            resultado = miCalendario.get(i).getId();
        }
        return resultado + 1;
    }

    //devuelve solo los registros guardados de un cultivo
    public ArrayList<ObjCalendario> listarCalendarioCultivo(int idCultivo){
        ArrayList<ObjCalendario> resultado = new ArrayList<>();
        ArrayList<ObjCalendario> miCalendario = almacen.listarCalendario();
        for (int i = 0; i < miCalendario.size(); i++){
            if (miCalendario.get(i).getIdCultivo() == idCultivo){
                resultado.add(miCalendario.get(i));
            }
        }
        return resultado;
    }

    //borra los registros guardados de un cultivo (así recalcular no duplica)
    public void borrarCalendarioCultivo(int idCultivo){
        ArrayList<ObjCalendario> miCalendario = almacen.listarCalendario();
        //se recorre de atrás hacia adelante para que al quitar no se corran las posiciones
        for (int i = miCalendario.size() - 1; i >= 0; i--){
            if (miCalendario.get(i).getIdCultivo() == idCultivo){
                almacen.quitarCalendario(i);
            }
        }
    }

    //revisa que el texto tenga solo dígitos: quita del 0 al 9 y no debe sobrar nada
    private boolean soloNumeros(String texto){
        String resto = texto;
        for (int i = 0; i <= 9; i++){
            resto = resto.replace(String.valueOf(i), "");
        }
        return resto.equals("");
    }

    //un año es bisiesto si es múltiplo de 4, salvo los múltiplos de 100 que no lo sean de 400
    private boolean esBisiesto(int anio){
        boolean bisiesto = false;
        if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0){
            bisiesto = true;
        }
        return bisiesto;
    }

    //cantidad de días que tiene un mes
    private int diasDelMes(int mes, int anio){
        int dias = 31;
        if (mes == 2){
            if (esBisiesto(anio)){
                dias = 29;
            } else{
                dias = 28;
            }
        } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11){
            dias = 30;
        }
        return dias;
    }

    //revisa que el texto sea una fecha real con formato dd/MM/yyyy (ej: 15/03/2026)
    public boolean fechaValida(String fecha){
        boolean valida = false;
        String[] partes = fecha.split("/");
        if (partes.length == 3){
            boolean formatoOk = soloNumeros(partes[0]) && soloNumeros(partes[1]) && soloNumeros(partes[2])
                    && partes[0].length() >= 1 && partes[0].length() <= 2
                    && partes[1].length() >= 1 && partes[1].length() <= 2
                    && partes[2].length() == 4;
            if (formatoOk){
                int dia = Integer.parseInt(partes[0]);
                int mes = Integer.parseInt(partes[1]);
                int anio = Integer.parseInt(partes[2]);
                if (mes >= 1 && mes <= 12 && dia >= 1 && dia <= diasDelMes(mes, anio)){
                    valida = true;
                }
            }
        }
        return valida;
    }

    //suma días a una fecha, de uno en uno, y devuelve {dia, mes, anio}
    private int[] sumarDias(int dia, int mes, int anio, int dias){
        for (int i = 0; i < dias; i++){
            dia = dia + 1;
            if (dia > diasDelMes(mes, anio)){
                dia = 1;
                mes = mes + 1;
                if (mes > 12){
                    mes = 1;
                    anio = anio + 1;
                }
            }
        }
        int[] resultado = {dia, mes, anio};
        return resultado;
    }

    //Calcula las aplicaciones de UN lote: una por cada paquete Activo de su cultivo.
    //fechaSiembra llega como texto dd/MM/yyyy. Devuelve la lista SIN guardar (con id = 0)
    public ArrayList<ObjCalendario> calcularLote(int idLote, int idCultivo, String fechaSiembra){
        ArrayList<ObjCalendario> resultado = new ArrayList<>();

        if (!fechaValida(fechaSiembra)){
            return resultado; //fecha dañada: no se calcula nada
        }

        String[] partes = fechaSiembra.split("/");
        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int anio = Integer.parseInt(partes[2]);

        ArrayList<ObjPaquete> paquetes = metodosPaque.listarPaquetesActivos(idCultivo);
        for (int i = 0; i < paquetes.size(); i++){
            //fecha de aplicación = fecha de siembra + días después de siembra
            int[] fecha = sumarDias(dia, mes, anio, paquetes.get(i).getDiasSiembra());

            ObjCalendario registro = new ObjCalendario(0, fecha[0], fecha[1], fecha[2],
                    idLote, idCultivo, paquetes.get(i).getIdAplicacion());
            resultado.add(registro);
        }
        return resultado;
    }
    
    //devuelve solo los lotes Activos de un cultivo
    public ArrayList<ObjLote> listarLotesActivos(int idCultivo){
        ArrayList<ObjLote> activos = new ArrayList<>();
        ArrayList<ObjLote> misLotes = almacenLote.listarLotes();
        for (int i = 0; i < misLotes.size(); i++){
            if (misLotes.get(i).getIdCultivo() == idCultivo && misLotes.get(i).getEstado() == 1){
                activos.add(misLotes.get(i));
            }
        }
        return activos;
    }

    //Calcula las aplicaciones de TODOS los lotes activos de un cultivo (todavía sin guardar)
    public ArrayList<ObjCalendario> calcularCultivo(int idCultivo){
        ArrayList<ObjCalendario> resultado = new ArrayList<>();
        ArrayList<ObjLote> lotes = listarLotesActivos(idCultivo);
        for (int i = 0; i < lotes.size(); i++){
            ArrayList<ObjCalendario> deLote = calcularLote(lotes.get(i).getId(), idCultivo, lotes.get(i).getFechaSiembra());
            for (int j = 0; j < deLote.size(); j++){
                resultado.add(deLote.get(j));
            }
        }
        return resultado;
    }
}
