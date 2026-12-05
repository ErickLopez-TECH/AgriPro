/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica;

import Datos.ArchivosE;
import Datos.EstructuraUser;
import Datos.ObjUsuario;
import Presentacion.FrmHome;
import java.util.ArrayList;

/**
 * git config user.name "Tu Nombre Específico" git config user.email
 * "correo-especifico-para-este-proyecto@dominio.com"
 *
 * @author triamus
 */
public class AgriPro {

    /**
     * @param args the command line arguments
     */
    static ArchivosE arch = new ArchivosE();
    static EstructuraUser almacen = new EstructuraUser();

    public static void crearArchivos() {
        arch.crearArchivos("Usuarios");
        arch.crearArchivos("Cultivos");
        arch.crearArchivos("Agroquimicos");
        arch.crearArchivos("Lotes");
        arch.crearArchivos("Aplicacion");
        arch.crearArchivos("Paquetes");
        arch.crearArchivos("Calendario");
    }

    public static void llenarListas() {
        arch.leerUsuarios();
        arch.leerCultivos();
        arch.leerAgroquimicos();
        arch.leerLotes();
        arch.leerAplicaciones();
        arch.leerPaquetes();
        arch.leerCalendario();
    }

    public static void main(String[] args) {
        // TODO code application logic here
        crearArchivos();
        llenarListas();
        
        ObjUsuario miUser = almacen.listarUser().get(0);
        FrmHome miVentana = new FrmHome(miUser);
        miVentana.setLocale(null);
        miVentana.setVisible(true);
    }

}
