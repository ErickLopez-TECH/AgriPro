/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import javax.swing.JOptionPane;

//-- bibliotecas para trabajar los archivos JSON 
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;

/**
 *
 * @author triamus
 *
 * usuarios, cultivos, Agroquimico, aplicacion
 */
public class ArchivosE {

    //constructor
    public ArchivosE() {

    }

    EstructuraUser almacen = new EstructuraUser();
    EstructuraCultivo almacenCulti = new EstructuraCultivo();
    EstructuraAgroquimico almacenAgro = new EstructuraAgroquimico();
    private EstructuraLote almacenLote = new EstructuraLote();
    EstructuraAplicacion almacenApli = new EstructuraAplicacion();
    EstructuraPaquete almacenPaque = new EstructuraPaquete();
    EstructuraCalendario almacenCalen = new EstructuraCalendario();

    //mensaje de error
    public void aviso(IOException e) {
        JOptionPane.showMessageDialog(null, e.toString(), "Atencion", JOptionPane.ERROR_MESSAGE);
    }

    //-------metodos con cualquier archivo (crear/Limpiar)-------
    public void crearArchivos(String nombreArch) {
        File miArchivo = new File(nombreArch + ".json");
        try {
            if (miArchivo.createNewFile()) {
                System.out.println("Archivo JSON Creado");
            } else {
                System.out.println("Archivo JSON ya existia");
            }
        } catch (IOException e) {
            aviso(e);
        }
    }

    public void limpiarArchivos(String nombreArch) {
        try {
            PrintWriter escritor = new PrintWriter(nombreArch + ".json");
            escritor.print(""); // Deja el archivo limpio
            escritor.close();
            System.out.println("Archivo JSON Limpio");
        } catch (IOException e) {
            aviso(e);
        }
    }

    //-------Método para escribir los usuarios en formato JSON-------
    public void escribeUsuarios() {

        try {
            ArrayList<ObjUsuario> miLista = almacen.listarUser();
            StringBuilder jsonContructor = new StringBuilder();

            // Iniciamos el arreglo JSON 
            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjUsuario usu = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(usu.getId()).append(",\n");
                jsonContructor.append("    \"Cedula\": \"").append(usu.getCedula()).append("\",\n");
                jsonContructor.append("    \"NombreCompleto\": \"").append(usu.getNombreCompleto()).append("\",\n");
                jsonContructor.append("    \"NombreUser\": \"").append(usu.getNombreUser()).append("\",\n");
                jsonContructor.append("    \"Clave\": \"").append(usu.getClave()).append("\",\n");
                jsonContructor.append("    \"Rol\": ").append(usu.getRol()).append(",\n");
                jsonContructor.append("    \"Estado\": ").append(usu.getEstado()).append("\n");

                // Si no es el último elemento, ponemos coma al cerrar la llave
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("  }\n");
                }
            }

            // Cerramos el arreglo JSON 
            jsonContructor.append("]");

            // Escribimos todo
            FileWriter escritor = new FileWriter("Usuarios.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("Usuarios guardados exitosamente en JSON.");

        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerUsuarios() {

        File archivo = new File("Usuarios.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Usuarios.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }
            lector.close();

            String textoJson = contenido.toString().trim();

            // Si está vacío o solo tiene "[]", salimos
            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            // Quitamos el corchete inicial '[' y final ']'
            textoJson = textoJson.substring(1, textoJson.length() - 1);

            // Separamos cada objeto por las llaves {}
            String[] objetosJson = textoJson.split("\\},\\s*\\{");

            // Bucle for  para recorrer cada objeto JSON encontrado
            for (int i = 0; i < objetosJson.length; i++) {
                String objStr = objetosJson[i];

                // Limpiamos llaves y comillas sobrantes
                String limpio = objStr.replace("{", "").replace("}", "").replace("\"", "").trim();
                String[] pares = limpio.split(",");

                ObjUsuario usu = new ObjUsuario();

                for (int j = 0; j < pares.length; j++) {
                    String par = pares[j];
                    String[] partes = par.split(":");

                    if (partes.length >= 2) {
                        String clave = partes[0].trim();
                        String valor = partes[1].trim();

                        switch (clave) {
                            case "id":
                                usu.setId(Integer.parseInt(valor));
                                break;
                            case "Cedula":
                                usu.setCedula(valor);
                                break;
                            case "NombreCompleto":
                                usu.setNombreCompleto(valor);
                                break;
                            case "NombreUser":
                                usu.setNombreUser(valor);
                                break;
                            case "Clave":
                                usu.setClave(valor);
                                break;
                            case "Rol":
                                usu.setRol(Integer.parseInt(valor));
                                break;
                            case "Estado":
                                usu.setEstado(Integer.parseInt(valor));
                                break;
                        }
                    }
                }

                almacen.agregarUser(usu);
            }

            System.out.println("Usuarios leidos correctamente desde JSON.");

        } catch (IOException e) {
            aviso(e);
        }
    }

    //-------Método para escribir los cultivos en formato JSON-------
    public void escribeCultivos() {
        try {
            ArrayList<ObjCultivo> miLista = almacenCulti.listarCultivo();
            StringBuilder jsonContructor = new StringBuilder();

            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjCultivo culti = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(culti.getId()).append(",\n");
                jsonContructor.append("    \"NombreComercial\": \"").append(culti.getNombreComer()).append("\",\n");
                jsonContructor.append("    \"NombreCientifico\": \"").append(culti.getNombreCientifico()).append("\",\n");
                jsonContructor.append("    \"Estado\": ").append(culti.getEstado()).append("\n");

                //validamos pata saber si es el ultimo obj o hay mas para poner una coma o no
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("   }\n");
                }
            }

            jsonContructor.append("]");

            //escribimos
            FileWriter escritor = new FileWriter("Cultivos.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("CUltivo guardados exitosamente en JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerCultivos() {
        File archivo = new File("Cultivos.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Cultivos.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }

            lector.close();

            String textoJson = contenido.toString().trim();

            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            // Quitamos el corchete inicial '[' y final ']'
            textoJson = textoJson.substring(1, textoJson.length() - 1);

            // Separamos cada objeto por las llaves {}
            String[] objetosJson = textoJson.split("\\},\\s*\\{");

            for (int i = 0; i < objetosJson.length; i++) {
                String objStr = objetosJson[i];

                // Limpiamos llaves y comillas sobrantes
                String limpio = objStr.replace("{", "").replace("}", "").replace("\"", "").trim();
                String[] pares = limpio.split(",");

                ObjCultivo culti = new ObjCultivo();

                for (int j = 0; j < pares.length; j++) {
                    String par = pares[j];
                    String[] partes = par.split(":");

                    if (partes.length >= 2) {
                        String clave = partes[0].trim();
                        String valor = partes[1].trim();

                        switch (clave) {
                            case "id":
                                culti.setId(Integer.parseInt(valor));
                                break;

                            case "NombreComercial":
                                culti.setNombreComer(valor);
                                break;

                            case "NombreCientifico":
                                culti.setNombreCientifico(valor);
                                break;

                            case "Estado":
                                culti.setEstado(Integer.parseInt(valor));
                                break;
                        }
                    }
                }
                almacenCulti.agregarCultivo(culti);
            }
            System.out.println("Usuarios leidos correctamente desde JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    //metodos para escribir aplicaciones y leer en el json
    public void escribeAplicacion() {
        try {
            ArrayList<ObjAplicacion> miLista = almacenApli.listarAplicacion();
            StringBuilder jsonContructor = new StringBuilder();

            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjAplicacion aplicacion = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(aplicacion.getId()).append(",\n");
                jsonContructor.append("    \"Nombre\": \"").append(aplicacion.getNombre()).append("\",\n");
                jsonContructor.append("    \"Justificacion\": \"").append(aplicacion.getJustificacion()).append("\",\n");
                jsonContructor.append("    \"Estado\": ").append(aplicacion.getEstado()).append(",\n");
                jsonContructor.append("    \"Detalle\": [\n");

                for (int d = 0; d < aplicacion.getDetalle().size(); d++) {

                    //Tomamos un detalle en la posición d
                    ObjDetalleAplicacion linea = aplicacion.getDetalle().get(d);

                    //Abrimos un objeto JSON para este detalle
                    jsonContructor.append("      {\n");
                    jsonContructor.append("        \"producto\": \"").append(linea.getProducto()).append("\",\n");
                    jsonContructor.append("        \"TipoAgroquimico\": \"").append(linea.getTipoAgroquimico()).append("\",\n");
                    jsonContructor.append("        \"dosisHectarea\": ").append(linea.getDosisHectarea()).append("\n");

                    //Si no es el último detalle, agregamos coma
                    if (d < aplicacion.getDetalle().size() - 1) {
                        jsonContructor.append("      },\n");
                    } else {
                        jsonContructor.append("      }\n");
                    }
                }

                // Cerramos el arreglo JSON de Detalle
                jsonContructor.append("    ]\n");

                //validamos pata saber si es el ultimo obj o hay mas para poner una coma o no
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("   }\n");
                }
            }

            jsonContructor.append("]");

            //escribimos
            FileWriter escritor = new FileWriter("Aplicacion.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("Aplicacion guardados exitosamente en JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    //-------Método para leer las aplicaciones desde formato JSON
    public void leerAplicaciones() {
        File archivo = new File("Aplicacion.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Aplicacion.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            // Leemos todo el archivo JSON y quitamos espacios extras de cada línea
            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }
            lector.close();

            String textoJson = contenido.toString().trim();

            // Si está vacío o solo tiene "[]", salimos
            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            // Limpiamos la lista antes de cargar para no duplicar registros
            EstructuraAplicacion.listaAplicaciones.clear();

            // Separamos cada aplicación donde empieza su clave "id":
            // La posición 0 es lo que está antes del primer id: (el '[' inicial), se ignora
            String[] objetosApp = textoJson.split("\"id\"\\s*:");

            for (int i = 1; i < objetosApp.length; i++) {
                // Reconstruimos el bloque de esta aplicación desde "id":
                String bloqueApp = "\"id\":" + objetosApp[i].trim();

                // Quitamos corchetes y llaves para limpiar la estructura
                bloqueApp = bloqueApp
                        .replace("[", "")
                        .replace("]", "")
                        .replace("{", "")
                        .replace("}", "")
                        .trim();

                // Si al final del bloque quedó una coma suelta, la quitamos
                if (bloqueApp.endsWith(",")) {
                    bloqueApp = bloqueApp.substring(0, bloqueApp.length() - 1).trim();
                }

                //Separamos la cabecera de la aplicación y su arreglo "Detalle"
                String[] partesDetalle = bloqueApp.split("\"Detalle\"\\s*:");
                String cabeceraLimpia = partesDetalle[0].replace("\"", "").trim();

                // Si la cabecera termina en coma (porque antes venía "Detalle":), la quitamos
                if (cabeceraLimpia.endsWith(",")) {
                    cabeceraLimpia = cabeceraLimpia.substring(0, cabeceraLimpia.length() - 1).trim();
                }

                ObjAplicacion aplicacion = new ObjAplicacion();
                String[] camposApp = cabeceraLimpia.split(",");

                for (int j = 0; j < camposApp.length; j++) {
                    String[] par = camposApp[j].split(":");
                    if (par.length >= 2) {
                        String clave = par[0].trim();
                        String valor = par[1].trim();

                        switch (clave) {
                            case "id":
                                aplicacion.setId(Integer.parseInt(valor));
                                break;
                            case "Nombre":
                                aplicacion.setNombre(valor);
                                break;
                            case "Justificacion":
                                aplicacion.setJustificacion(valor);
                                break;
                            case "Estado":
                                aplicacion.setEstado(Integer.parseInt(valor));
                                break;
                        }
                    }
                }

                //  Cargamos todos los detalles  para esta aplicación
                if (partesDetalle.length >= 2) {
                    String detalleLimpio = partesDetalle[1].replace("\"", "").trim();

                    if (detalleLimpio.endsWith(",")) {
                        detalleLimpio = detalleLimpio.substring(0, detalleLimpio.length() - 1).trim();
                    }

                    if (!detalleLimpio.isEmpty()) {
                        String[] elementosDetalle = detalleLimpio.split(",");
                        ObjDetalleAplicacion detalleActual = null;

                        for (int d = 0; d < elementosDetalle.length; d++) {
                            String[] parDetalle = elementosDetalle[d].split(":");
                            if (parDetalle.length >= 2) {
                                String claveDet = parDetalle[0].trim();
                                String valorDet = parDetalle[1].trim();

                                switch (claveDet) {
                                    case "producto":
                                        // Si ya había un detalle armado, lo agregamos antes de iniciar otro
                                        if (detalleActual != null) {
                                            aplicacion.agregarLinea(detalleActual);
                                        }
                                        detalleActual = new ObjDetalleAplicacion();
                                        detalleActual.setProducto(valorDet);
                                        break;
                                    case "TipoAgroquimico":
                                        if (detalleActual != null) {
                                            detalleActual.setTipoAgroquimico(valorDet);
                                        }
                                        break;
                                    case "dosisHectarea":
                                        if (detalleActual != null) {
                                            detalleActual.setDosisHectarea(Double.parseDouble(valorDet));
                                        }
                                        break;
                                }
                            }
                        }

                        // Agregamos la última línea de detalle procesada
                        if (detalleActual != null) {
                            aplicacion.agregarLinea(detalleActual);
                        }
                    }
                }

                // Guardamos la aplicación completa en la estructura
                almacenApli.agregarAplicacion(aplicacion);
            }

            System.out.println("Aplicaciones leidas correctamente desde JSON.");

        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, e.toString(), "Atencion", JOptionPane.ERROR_MESSAGE);
        }
    }

    //-------Método para escribir los Agro Quimicos en formato JSON-------
    public void escribeAgroquimicos() {
        try {
            ArrayList<ObjAgroquimico> miLista = almacenAgro.listarAgroquimico();
            StringBuilder jsonConstructor = new StringBuilder();

            //Iniciamos el arreglo JSON
            jsonConstructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjAgroquimico agro = miLista.get(i);

                jsonConstructor.append("  {\n");
                jsonConstructor.append("    \"id\": ").append(agro.getId()).append(",\n");
                jsonConstructor.append("    \"NombreComercial\": \"").append(limpiarTexto(agro.getNombreComercial())).append("\",\n");
                jsonConstructor.append("    \"Reactivo\": \"").append(limpiarTexto(agro.getReactivo())).append("\",\n");
                jsonConstructor.append("    \"Presentacion\": \"").append(limpiarTexto(agro.getPresentacion())).append("\",\n");
                jsonConstructor.append("    \"DosisHectarea\": ").append(agro.getDosisHectarea()).append(",\n");
                jsonConstructor.append("    \"Tipo\": \"").append(limpiarTexto(agro.getTipo())).append("\",\n");
                jsonConstructor.append("    \"Estado\": ").append(agro.getEstado()).append("\n");

                //si no es el último objeto se pone coma al cerrar la llave
                if (i < miLista.size() - 1) {
                    jsonConstructor.append("  },\n");
                } else {
                    jsonConstructor.append("  }\n");
                }
            }

            //Cerramos el arreglo JSON
            jsonConstructor.append("]");

            //Escribimos todo el texto de una vez
            FileWriter escritor = new FileWriter("Agroquimicos.json");
            escritor.write(jsonConstructor.toString());
            escritor.close();

            System.out.println("Agroquimicos guardados exitosamente en JSON.");

        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerAgroquimicos() {
        File archivo = new File("Agroquimicos.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Agroquimicos.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            //Se junta todo el archivo en un solo texto
            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();
            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }
            lector.close();

            //Cada objeto empieza donde aparece "id":, así que se parte el texto en esos puntos.
            //La posición 0 es lo que había antes del primer id (el corchete y la llave), se ignora.
            //Si el archivo está vacío o es "[]", el for no se ejecuta.
            String[] objetos = contenido.toString().split("\"id\":");

            for (int i = 1; i < objetos.length; i++) {
                String objeto = "\"id\":" + objetos[i];

                ObjAgroquimico agro = new ObjAgroquimico();
                agro.setId(Integer.parseInt(valorJson(objeto, "id")));
                agro.setNombreComercial(valorJson(objeto, "NombreComercial"));
                agro.setReactivo(valorJson(objeto, "Reactivo"));
                agro.setPresentacion(valorJson(objeto, "Presentacion"));
                agro.setDosisHectarea(Double.parseDouble(valorJson(objeto, "DosisHectarea")));
                agro.setTipo(valorJson(objeto, "Tipo"));
                agro.setEstado(Integer.parseInt(valorJson(objeto, "Estado")));

                almacenAgro.agregarAgroquimico(agro);
            }

            System.out.println("Agroquimicos leidos correctamente desde JSON.");

        } catch (IOException e) {
            aviso(e);
        }
    }

    //Busca una clave dentro del texto de un objeto JSON y devuelve su valor sin comillas.
    private String valorJson(String objeto, String clave) {
        String buscar = "\"" + clave + "\":";
        int inicio = objeto.indexOf(buscar);
        if (inicio == -1) {
            return "";
        }

        //el valor empieza justo después de los dos puntos
        String resto = objeto.substring(inicio + buscar.length()).trim();
        String valor = "";

        if (resto.startsWith("\"")) {
            int fin = resto.indexOf("\"", 1);
            valor = resto.substring(1, fin);
        } else {
            int fin = resto.length();
            int coma = resto.indexOf(",");
            int llave = resto.indexOf("}");
            if (coma != -1 && coma < fin) {
                fin = coma;
            }
            if (llave != -1 && llave < fin) {
                fin = llave;
            }
            valor = resto.substring(0, fin).trim();
        }
        return valor;
    }

    //Cambia las comillas dobles por simples: una comilla doble dentro del texto
    //cerraría el valor del JSON antes de tiempo
    private String limpiarTexto(String texto) {
        return texto.replace("\"", "'");
    }

    //--Método para escribir los lotes en formato JSON
    public void escribeLotes() {
        try {
            ArrayList<ObjLote> miLista = almacenLote.listarLotes();
            StringBuilder jsonContructor = new StringBuilder();

            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjLote lote = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(lote.getId()).append(",\n");
                jsonContructor.append("    \"Nombre\": \"").append(lote.getNombre()).append("\",\n");
                jsonContructor.append("    \"IdCultivo\": ").append(lote.getIdCultivo()).append(",\n");
                jsonContructor.append("    \"TipoMedida\": ").append(lote.getTipoMedida()).append(",\n");
                jsonContructor.append("    \"Area\": ").append(lote.getArea()).append(",\n");
                jsonContructor.append("    \"Hectareaje\": ").append(lote.getHectareaje()).append(",\n");
                jsonContructor.append("    \"FechaSiembra\": \"").append(lote.getFechaSiembra()).append("\",\n");
                jsonContructor.append("    \"Estado\": ").append(lote.getEstado()).append("\n");

                //validamos pata saber si es el ultimo obj o hay mas para poner una coma o no
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("   }\n");
                }
            }

            jsonContructor.append("]");

            //escribimos
            FileWriter escritor = new FileWriter("Lotes.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("Lotes guardados exitosamente en JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerLotes() {
        File archivo = new File("Lotes.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Lotes.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }

            lector.close();

            String textoJson = contenido.toString().trim();

            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            textoJson = textoJson.substring(1, textoJson.length() - 1);

            // Separamos cada objeto por las llaves {}
            String[] objetosJson = textoJson.split("\\},\\s*\\{");

            for (int i = 0; i < objetosJson.length; i++) {
                String objStr = objetosJson[i];

                // Limpiamos llaves y comillas sobrantes
                String limpio = objStr.replace("{", "").replace("}", "").replace("\"", "").trim();
                String[] pares = limpio.split(",");

                ObjLote lote = new ObjLote();

                for (int j = 0; j < pares.length; j++) {
                    String par = pares[j];
                    String[] partes = par.split(":");

                    if (partes.length >= 2) {
                        String clave = partes[0].trim();
                        String valor = partes[1].trim();

                        switch (clave) {
                            case "id":
                                lote.setId(Integer.parseInt(valor));
                                break;

                            case "Nombre":
                                lote.setNombre(valor);
                                break;

                            case "IdCultivo":
                                lote.setIdCultivo(Integer.parseInt(valor));
                                break;

                            case "TipoMedida":
                                lote.setTipoMedida(Integer.parseInt(valor));
                                break;

                            case "Area":
                                lote.setArea(Double.parseDouble(valor));
                                break;

                            case "Hectareaje":
                                lote.setHectareaje(Double.parseDouble(valor));
                                break;

                            case "FechaSiembra":
                                lote.setFechaSiembra(valor);
                                break;

                            case "Estado":
                                lote.setEstado(Integer.parseInt(valor));
                                break;
                        }
                    }
                }
                almacenLote.agregarLote(lote);
            }
            System.out.println("Lotes leidos correctamente desde JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }
    
    //-------Método para escribir los paquetes en formato JSON-------
    public void escribePaquetes(){
        try {
            ArrayList<ObjPaquete> miLista = almacenPaque.listarPaquete();
            StringBuilder jsonContructor = new StringBuilder();

            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjPaquete paque = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(paque.getId()).append(",\n");
                jsonContructor.append("    \"Nombre\": \"").append(paque.getNombre()).append("\",\n");
                jsonContructor.append("    \"IdCultivo\": ").append(paque.getIdCultivo()).append(",\n");
                jsonContructor.append("    \"IdAplicacion\": ").append(paque.getIdAplicacion()).append(",\n");
                jsonContructor.append("    \"DiasSiembra\": ").append(paque.getDiasSiembra()).append(",\n");
                jsonContructor.append("    \"Estado\": ").append(paque.getEstado()).append("\n");

                //si no es el último objeto, se pone coma al cerrar la llave
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("  }\n");
                }
            }

            jsonContructor.append("]");

            FileWriter escritor = new FileWriter("Paquetes.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("Paquetes guardados exitosamente en JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerPaquetes(){
        File archivo = new File("Paquetes.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Paquetes.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }
            lector.close();

            String textoJson = contenido.toString().trim();

            //si está vacío o solo tiene "[]", no hay nada que leer
            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            //quitamos el corchete inicial '[' y final ']'
            textoJson = textoJson.substring(1, textoJson.length() - 1);

            //separamos cada objeto por las llaves {}
            String[] objetosJson = textoJson.split("\\},\\s*\\{");

            for (int i = 0; i < objetosJson.length; i++) {
                String objStr = objetosJson[i];

                //limpiamos llaves y comillas sobrantes
                String limpio = objStr.replace("{", "").replace("}", "").replace("\"", "").trim();
                String[] pares = limpio.split(",");

                ObjPaquete paque = new ObjPaquete();

                for (int j = 0; j < pares.length; j++) {
                    String par = pares[j];
                    String[] partes = par.split(":");

                    if (partes.length >= 2) {
                        String clave = partes[0].trim();
                        String valor = partes[1].trim();

                        switch (clave) {
                            case "id":
                                paque.setId(Integer.parseInt(valor));
                                break;
                            case "Nombre":
                                paque.setNombre(valor);
                                break;
                            case "IdCultivo":
                                paque.setIdCultivo(Integer.parseInt(valor));
                                break;
                            case "IdAplicacion":
                                paque.setIdAplicacion(Integer.parseInt(valor));
                                break;
                            case "DiasSiembra":
                                paque.setDiasSiembra(Integer.parseInt(valor));
                                break;
                            case "Estado":
                                paque.setEstado(Integer.parseInt(valor));
                                break;
                        }
                    }
                }
                almacenPaque.agregarPaquete(paque);
            }
            System.out.println("Paquetes leidos correctamente desde JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }
    
    //-------Método para escribir el calendario en formato JSON-------
    public void escribeCalendario(){
        try {
            ArrayList<ObjCalendario> miLista = almacenCalen.listarCalendario();
            StringBuilder jsonContructor = new StringBuilder();

            jsonContructor.append("[\n");

            for (int i = 0; i < miLista.size(); i++) {
                ObjCalendario calen = miLista.get(i);

                jsonContructor.append("  {\n");
                jsonContructor.append("    \"id\": ").append(calen.getId()).append(",\n");
                jsonContructor.append("    \"Dia\": ").append(calen.getDia()).append(",\n");
                jsonContructor.append("    \"Mes\": ").append(calen.getMes()).append(",\n");
                jsonContructor.append("    \"Anio\": ").append(calen.getAnio()).append(",\n");
                jsonContructor.append("    \"IdLote\": ").append(calen.getIdLote()).append(",\n");
                jsonContructor.append("    \"IdCultivo\": ").append(calen.getIdCultivo()).append(",\n");
                jsonContructor.append("    \"IdAplicacion\": ").append(calen.getIdAplicacion()).append("\n");

                //si no es el último objeto, se pone coma al cerrar la llave
                if (i < miLista.size() - 1) {
                    jsonContructor.append("  },\n");
                } else {
                    jsonContructor.append("  }\n");
                }
            }

            jsonContructor.append("]");

            FileWriter escritor = new FileWriter("Calendario.json");
            escritor.write(jsonContructor.toString());
            escritor.close();

            System.out.println("Calendario guardado exitosamente en JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }

    public void leerCalendario(){
        File archivo = new File("Calendario.json");
        if (!archivo.exists()) {
            System.out.println("El archivo Calendario.json no existe todavía.");
            return;
        }

        try {
            FileReader miArchivo = new FileReader(archivo);
            BufferedReader lector = new BufferedReader(miArchivo);

            StringBuilder contenido = new StringBuilder();
            String linea = lector.readLine();

            while (linea != null) {
                contenido.append(linea.trim());
                linea = lector.readLine();
            }
            lector.close();

            String textoJson = contenido.toString().trim();

            //si está vacío o solo tiene "[]", no hay nada que leer
            if (textoJson.equals("[]") || textoJson.isEmpty()) {
                return;
            }

            //quita el corchete inicial '[' y final ']'
            textoJson = textoJson.substring(1, textoJson.length() - 1);

            //separa cada objeto por las llaves {}
            String[] objetosJson = textoJson.split("\\},\\s*\\{");

            for (int i = 0; i < objetosJson.length; i++) {
                String objStr = objetosJson[i];

                //limpia llaves y comillas sobrantes
                String limpio = objStr.replace("{", "").replace("}", "").replace("\"", "").trim();
                String[] pares = limpio.split(",");

                ObjCalendario calen = new ObjCalendario();

                for (int j = 0; j < pares.length; j++) {
                    String par = pares[j];
                    String[] partes = par.split(":");

                    if (partes.length >= 2) {
                        String clave = partes[0].trim();
                        String valor = partes[1].trim();

                        switch (clave) {
                            case "id":
                                calen.setId(Integer.parseInt(valor));
                                break;
                            case "Dia":
                                calen.setDia(Integer.parseInt(valor));
                                break;
                            case "Mes":
                                calen.setMes(Integer.parseInt(valor));
                                break;
                            case "Anio":
                                calen.setAnio(Integer.parseInt(valor));
                                break;
                            case "IdLote":
                                calen.setIdLote(Integer.parseInt(valor));
                                break;
                            case "IdCultivo":
                                calen.setIdCultivo(Integer.parseInt(valor));
                                break;
                            case "IdAplicacion":
                                calen.setIdAplicacion(Integer.parseInt(valor));
                                break;
                        }
                    }
                }
                almacenCalen.agregarCalendario(calen);
            }
            System.out.println("Calendario leído correctamente desde JSON.");
        } catch (IOException e) {
            aviso(e);
        }
    }
}
