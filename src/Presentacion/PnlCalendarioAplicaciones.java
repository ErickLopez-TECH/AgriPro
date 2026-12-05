/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Presentacion;

import Datos.EstructuraCalendario;
import Datos.ObjAplicacion;
import Datos.ObjCalendario;
import Datos.ObjCultivo;
import Datos.ObjLote;
import Logica.MetodosCalendario;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Reporte de Calendario de Aplicaciones (solo lectura).
 *
 * Fecha de aplicación = fecha de siembra del lote + días después de siembra del paquete.
 * Se calcula al vuelo con los lotes Activos y los paquetes de aplicaciones Activos del
 * mismo cultivo. No guarda ningún registro.
 *
 * @author jdavi
 */
public class PnlCalendarioAplicaciones extends JPanel implements ActionListener {

    

    // Colores del diseño
    private Color colorTexto = new Color(70, 52, 35);
    private Color colorBorde = new Color(205, 195, 170);
    private Color colorDorado = new Color(232, 178, 58);
    private Color colorApagado = new Color(140, 120, 95);

    // Colores según la cantidad de aplicaciones del día
    private Color fondoSin = new Color(255, 255, 255);
    private Color fondoBaja  = new Color(228, 240, 222);
    private Color fondoMedia = new Color(252, 238, 196);
    private Color fondoAlta  = new Color(246, 212, 200);
    private Color textoBaja = new Color(56, 100, 45);
    private Color textoMedia = new Color(140, 95, 0);
    private Color textoAlta = new Color(150, 60, 40);

    // 1 a 2 = baja | 3 a 5 = media | 6 o más = alta
    private int umbralMedia = 3;
    private int umbralAlta = 6;

    private String[] diasSemana = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};

    
    
    private ArrayList<ObjCalendario> todas = new ArrayList<>();   // aplicaciones de todos los años
    private ArrayList<ObjCalendario> delAnio = new ArrayList<>(); // solo las del año elegido

    private int anioSel;
    private int mesSel = 0;          // 1 a 12 (0 = todavía sin definir)
    private LocalDate diaSel = null; // null = se muestra todo el año
    private boolean cargando = false; // evita que los combos disparen eventos mientras se llenan

    EstructuraCalendario miAlmacenCale = new EstructuraCalendario();
    MetodosCalendario misMetodosCale = new MetodosCalendario();
    
    public PnlCalendarioAplicaciones() {
        initComponents();
        
        configurarVista();
        recargar();
    }

    

    

   

    
    

    /** Vuelve a leer los datos y redibuja. Llamar al mostrar el panel si otros módulos pudieron cambiar datos. */
    public void recargar() {
        todas = miAlmacenCale.listarCalendario();
        
        ordenarPorFecha(todas);
        cargarAnios();
        refrescarAnio();
    }

    private LocalDate fechaDe(ObjCalendario c) {
        if (c == null || c.getAnio() <= 0 || c.getMes() < 1 || c.getMes() > 12 || c.getDia() < 1 || c.getDia() > 31) {
            return null;
        }
        try {
            return LocalDate.of(c.getAnio(), c.getMes(), c.getDia());
        } catch (Exception e) {
            return null;
        }
    }
   

    // Ordena de la fecha más próxima a la más lejana 
    private void ordenarPorFecha(ArrayList<ObjCalendario> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            int indiceMenor = i;

            for (int j = i + 1; j < lista.size(); j++) {
                ObjCalendario candidato = lista.get(j);
                ObjCalendario menorActual = lista.get(indiceMenor);

                if (comparar(candidato, menorActual) < 0) {
                    indiceMenor = j;
                }
            }

            if (indiceMenor != i) {
                ObjCalendario temp = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temp);
            }
        }
    }

    // Compara por fecha si son iguales, por lote si siguen iguales, por aplicación
    private int comparar(ObjCalendario a, ObjCalendario b) {
        LocalDate fa = fechaDe(a);
        LocalDate fb = fechaDe(b);

        if (fa == null && fb == null) return 0;
        if (fa == null) return 1;
        if (fb == null) return -1;

        int resultado = fa.compareTo(fb);
        if (resultado == 0) {
            resultado = Integer.compare(a.getIdLote(), b.getIdLote());
        }
        if (resultado == 0) {
            resultado = Integer.compare(a.getIdAplicacion(), b.getIdAplicacion());
        }
        return resultado;
    }

    

    // Cuenta cuántas aplicaciones hay en una fecha dentro del año elegido
    private int cantidad(LocalDate fecha) {
        int contador = 0;
        for (int i = 0; i < delAnio.size(); i++) {
            LocalDate f = fechaDe(delAnio.get(i));
            if (f != null && f.equals(fecha)) {
                contador++;
            }
        }
        return contador;
    }

    // Devuelve la fecha como dd/MM/yyyy
    private String formatoFecha(LocalDate fecha) {
        String dia = String.valueOf(fecha.getDayOfMonth());
        if (fecha.getDayOfMonth() < 10) {
            dia = "0" + dia;
        }
        String mes = String.valueOf(fecha.getMonthValue());
        if (fecha.getMonthValue() < 10) {
            mes = "0" + mes;
        }
        return dia + "/" + mes + "/" + fecha.getYear();
    }

    //------------------------------Año / mes------------------------------//
    private void cargarAnios() {
        LocalDate hoy = LocalDate.now();
        int actual = hoy.getYear();

        ArrayList<Integer> anios = new ArrayList<>();
        anios.add(actual);
        for (int i = 0; i < todas.size(); i++) {
            LocalDate f = fechaDe(todas.get(i));
            if (f != null) {
                int anio = f.getYear();
                if (!anios.contains(anio)) {
                    anios.add(anio);
                }
            }
        }

        for (int i = 0; i < anios.size() - 1; i++) {
            for (int j = i + 1; j < anios.size(); j++) {
                if (anios.get(i) > anios.get(j)) {
                    int temp = anios.get(i);
                    anios.set(i, anios.get(j));
                    anios.set(j, temp);
                }
            }
        }

        int elegido = actual;
        Object sel = cmbAnio.getSelectedItem();
        if (sel != null && !sel.toString().isEmpty()) {
            try {
                int previo = Integer.parseInt(sel.toString());
                if (anios.contains(previo)) {
                    elegido = previo;
                }
            } catch (NumberFormatException ignored) {
            }
        }

        cargando = true;
        cmbAnio.removeAllItems();
        for (int i = 0; i < anios.size(); i++) {
            cmbAnio.addItem(String.valueOf(anios.get(i)));
        }

        cmbAnio.setSelectedItem(String.valueOf(elegido));
        anioSel = elegido;

        if (anioSel == actual) {
            mesSel = hoy.getMonthValue();
        } else {
            mesSel = 1;
        }
        cmbMes.setSelectedIndex(mesSel - 1);
        cargando = false;
    }

    private boolean anioDisponible(int anio) {
        String buscado = String.valueOf(anio);
        for (int i = 0; i < cmbAnio.getItemCount(); i++) {
            if (cmbAnio.getItemAt(i).equals(buscado)) {
                return true;
            }
        }
        return false;
    }

    // Se queda solo con las aplicaciones del año elegido y redibuja calendario y tabla
    private void refrescarAnio() {
        delAnio.clear();
        for (int i = 0; i < todas.size(); i++) {
            LocalDate f = fechaDe(todas.get(i));
            if (f != null && f.getYear() == anioSel) {
                delAnio.add(todas.get(i));
            }
        }
        if (diaSel != null && diaSel.getYear() != anioSel) {
            diaSel = null;
        }
        dibujarCalendario();
        llenarTabla();
    }

    // delta = -1 (mes anterior) o 1 (mes siguiente)
    private void cambiarMes(int delta) {
        int nuevoMes = mesSel + delta;
        int nuevoAnio = anioSel;
        if (nuevoMes < 1) {
            nuevoMes = 12;
            nuevoAnio = anioSel - 1;
        }
        if (nuevoMes > 12) {
            nuevoMes = 1;
            nuevoAnio = anioSel + 1;
        }
        if (nuevoAnio != anioSel && anioDisponible(nuevoAnio) == false) {
            return; // no hay datos en ese año
        }

        boolean cambioAnio = false;
        cargando = true;
        if (nuevoAnio != anioSel) {
            anioSel = nuevoAnio;
            cmbAnio.setSelectedItem(String.valueOf(anioSel));
            cambioAnio = true;
        }
        mesSel = nuevoMes;
        cmbMes.setSelectedIndex(mesSel - 1);
        cargando = false;

        diaSel = null;
        if (cambioAnio) {
            refrescarAnio();
        } else {
            dibujarCalendario();
            llenarTabla();
        }
    }

    //------------------------------Calendario visual------------------------------//
    private void configurarVista() {
        // Encabezado Lun a Dom
        pnlDiasSemana.setLayout(new GridLayout(1, 7, 2, 0));
        for (int i = 0; i < diasSemana.length; i++) {
            JLabel lbl = new JLabel(diasSemana[i], SwingConstants.CENTER);
            lbl.setFont(new Font("Tahoma", Font.BOLD, 12));
            lbl.setForeground(colorApagado);
            pnlDiasSemana.add(lbl);
        }

        // Cuadrícula de 7 columnas 
        pnlCalendario.setLayout(new GridLayout(6, 7, 0, 0));
        
        agregarIndicador();
    }

    private void agregarIndicador() {
        
        lblBaja.setOpaque(true);
        lblBaja.setBackground(fondoBaja);
        lblBaja.setForeground(textoBaja);
        lblBaja.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblBaja.setBorder(BorderFactory.createLineBorder(colorBorde));
        
        lblSinIndicador.setOpaque(true);
        lblSinIndicador.setBackground(fondoSin);
        lblSinIndicador.setForeground(colorTexto);
        lblSinIndicador.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblSinIndicador.setBorder(BorderFactory.createLineBorder(colorBorde));
        
        lblMediaIndicador.setOpaque(true);
        lblMediaIndicador.setBackground(fondoMedia);
        lblMediaIndicador.setForeground(textoMedia);
        lblMediaIndicador.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblMediaIndicador.setBorder(BorderFactory.createLineBorder(colorBorde));
        
        lblAltaIndicador.setOpaque(true);
        lblAltaIndicador.setBackground(fondoAlta);
        lblAltaIndicador.setForeground(textoAlta);
        lblAltaIndicador.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblAltaIndicador.setBorder(BorderFactory.createLineBorder(colorBorde));
        
        
    }
    private void dibujarCalendario() {
        pnlCalendario.removeAll();

        LocalDate primero = LocalDate.of(anioSel, mesSel, 1);
        int desfase = primero.getDayOfWeek().getValue() - 1; // lunes = 0
        int diasDelMes = primero.lengthOfMonth();

        for (int i = 0; i < 42; i++) {
            int dia = i - desfase + 1;
            if (dia < 1 || dia > diasDelMes) {
                pnlCalendario.add(crearCeldaVacia());
            } else {
                LocalDate fecha = LocalDate.of(anioSel, mesSel, dia);
                int n = cantidad(fecha);
                if (chkSoloConInfo.isSelected() && n == 0) {
                    pnlCalendario.add(crearCeldaVacia());
                } else {
                    pnlCalendario.add(crearCeldaDia(dia, fecha, n));
                }
            }
        }
        pnlCalendario.revalidate();
        pnlCalendario.repaint();
    }

    private JPanel crearCeldaVacia() {
        JPanel vacia = new JPanel();
        vacia.setOpaque(false);
        return vacia;
    }

    // Botón de un día: muestra el número y, si hay aplicaciones, la cantidad entre paréntesis
    private JButton crearCeldaDia(int dia, LocalDate fecha, int n) {
        JButton boton = new JButton();

        String texto = String.valueOf(dia);
        if (n > 0) {
            texto = texto + "  (" + n + ")";
        }
        boton.setText(texto);
        boton.setFont(new Font("Tahoma", Font.BOLD, 12));
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setForeground(colorTextoCarga(n));
        boton.setBackground(colorFondoCarga(n));
        
        
        

        // Borde: día seleccionado (café), hoy (dorado) 
        if (fecha.equals(diaSel)) {
            boton.setBorder(BorderFactory.createLineBorder(colorTexto, 3));
        } else if (fecha.equals(LocalDate.now())) {
            boton.setBorder(BorderFactory.createLineBorder(colorDorado, 2));
        } else {
            boton.setBorder(BorderFactory.createLineBorder(colorBorde));
        }

        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setToolTipText(formatoFecha(fecha) + " - " + n + " aplicación(es)");
        boton.setActionCommand(String.valueOf(dia)); // el número de día identifica el botón
        boton.addActionListener(this);
        return boton;
    }

    private Color colorFondoCarga(int n) {
        if (n == 0) {
            return fondoSin;
        } else if (n < umbralMedia) {
            return fondoBaja;
        } else if (n < umbralAlta) {
            return fondoMedia;
        } else {
            return fondoAlta;
        }
    }

    private Color colorTextoCarga(int n) {
        if (n == 0) {
            return colorTexto;
        } else if (n < umbralMedia) {
            return textoBaja;
        } else if (n < umbralAlta) {
            return textoMedia;
        } else {
            return textoAlta;
        }
    }

    // Clic en un día del calendario: se filtra la tabla por esa fecha
    @Override
    public void actionPerformed(ActionEvent evt) {
        int dia = Integer.parseInt(evt.getActionCommand());
        diaSel = LocalDate.of(anioSel, mesSel, dia);
        dibujarCalendario(); // vuelve a pintar para resaltar el día elegido
        llenarTabla();
    }

    
    private String textoLote(int idLote) {
        ObjLote miLote = misMetodosCale.buscarLote(idLote);
        return miLote.getNombre(); 
    }

    private String textoCultivo(int idCultivo) {
        ObjCultivo miCulti = misMetodosCale.buscarCultivo(idCultivo);
        return miCulti.getNombreComer();
    }

    private String textoAplicacion(int idAplicacion) {
        ObjAplicacion miapli = misMetodosCale.buscarApli(idAplicacion);
        
        return miapli.getNombre(); 
    }
    
    
    private void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tblDatos.getModel();
        modelo.setRowCount(0);

        int n = 0;
        for (int i = 0; i < delAnio.size(); i++) {
            ObjCalendario c = delAnio.get(i);
            LocalDate f = fechaDe(c);
            if (f != null && (diaSel == null || f.equals(diaSel))) {
                modelo.addRow(new Object[]{
                    formatoFecha(f),
                    textoLote(c.getIdLote()),
                    textoCultivo(c.getIdCultivo()),
                    textoAplicacion(c.getIdAplicacion())
                });
                n++;
            }
        }

        String cuenta;
        if (n == 0) {
            cuenta = "sin aplicaciones programadas";
        } else if (n == 1) {
            cuenta = "1 aplicación";
        } else {
            cuenta = n + " aplicaciones";
        }

        if (diaSel == null) {
            lblResumen.setText("Todo el año " + anioSel + ": " + cuenta);
        } else {
            lblResumen.setText("Día " + formatoFecha(diaSel) + ": " + cuenta);
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        pnlSubrayado = new javax.swing.JPanel();
        lblDescripcion = new javax.swing.JLabel();
        lblResumen = new javax.swing.JLabel();
        pnlTarjeta = new javax.swing.JPanel();
        lblAnio = new javax.swing.JLabel();
        cmbAnio = new javax.swing.JComboBox<>();
        lblMes = new javax.swing.JLabel();
        cmbMes = new javax.swing.JComboBox<>();
        btnMesAnt = new javax.swing.JButton();
        btnMesSig = new javax.swing.JButton();
        chkSoloConInfo = new javax.swing.JCheckBox();
        btnVerAnio = new javax.swing.JButton();
        pnlDiasSemana = new javax.swing.JPanel();
        pnlCalendario = new javax.swing.JPanel();
        pnlLeyenda = new javax.swing.JPanel();
        lblBaja = new javax.swing.JLabel();
        lblSinIndicador = new javax.swing.JLabel();
        lblMediaIndicador = new javax.swing.JLabel();
        lblAltaIndicador = new javax.swing.JLabel();

        setBackground(new java.awt.Color(247, 242, 228));
        setMaximumSize(new java.awt.Dimension(650, 630));
        setMinimumSize(new java.awt.Dimension(650, 630));
        setPreferredSize(new java.awt.Dimension(650, 630));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        jScrollPane1.setViewportBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));

        tblDatos.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Lote", "Cultivo", "Aplicación"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDatos.setToolTipText("");
        tblDatos.setFillsViewportHeight(true);
        tblDatos.setRowHeight(25);
        jScrollPane1.setViewportView(tblDatos);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 424, 600, 186));

        lblTitulo.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(70, 52, 35));
        lblTitulo.setText("Calendario de Aplicaciones");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 15, 420, 30));

        pnlSubrayado.setBackground(new java.awt.Color(232, 178, 58));
        add(pnlSubrayado, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 50, 60, 4));

        lblDescripcion.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(140, 120, 95));
        lblDescripcion.setText("Fecha de siembra + días después de siembra");
        add(lblDescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(95, 42, -1, -1));

        lblResumen.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        lblResumen.setForeground(new java.awt.Color(140, 120, 95));
        lblResumen.setText("Todo el año");
        add(lblResumen, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 402, 600, 18));

        pnlTarjeta.setBackground(new java.awt.Color(255, 255, 255));
        pnlTarjeta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        pnlTarjeta.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblAnio.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblAnio.setForeground(new java.awt.Color(70, 52, 35));
        lblAnio.setText("Año");
        pnlTarjeta.add(lblAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 6, -1, -1));

        cmbAnio.setBackground(new java.awt.Color(255, 255, 255));
        cmbAnio.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbAnio.setForeground(new java.awt.Color(70, 52, 35));
        cmbAnio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2026" }));
        cmbAnio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        cmbAnio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbAnioActionPerformed(evt);
            }
        });
        pnlTarjeta.add(cmbAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 26, 85, 28));

        lblMes.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblMes.setForeground(new java.awt.Color(70, 52, 35));
        lblMes.setText("Mes");
        pnlTarjeta.add(lblMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 6, -1, -1));

        cmbMes.setBackground(new java.awt.Color(255, 255, 255));
        cmbMes.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        cmbMes.setForeground(new java.awt.Color(70, 52, 35));
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        cmbMes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        cmbMes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMesActionPerformed(evt);
            }
        });
        pnlTarjeta.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 26, 125, 28));

        btnMesAnt.setBackground(new java.awt.Color(247, 242, 228));
        btnMesAnt.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnMesAnt.setForeground(new java.awt.Color(70, 52, 35));
        btnMesAnt.setText("<");
        btnMesAnt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        btnMesAnt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMesAntActionPerformed(evt);
            }
        });
        pnlTarjeta.add(btnMesAnt, new org.netbeans.lib.awtextra.AbsoluteConstraints(243, 26, 32, 28));

        btnMesSig.setBackground(new java.awt.Color(247, 242, 228));
        btnMesSig.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnMesSig.setForeground(new java.awt.Color(70, 52, 35));
        btnMesSig.setText(">");
        btnMesSig.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        btnMesSig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMesSigActionPerformed(evt);
            }
        });
        pnlTarjeta.add(btnMesSig, new org.netbeans.lib.awtextra.AbsoluteConstraints(279, 26, 32, 28));

        chkSoloConInfo.setBackground(new java.awt.Color(255, 255, 255));
        chkSoloConInfo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        chkSoloConInfo.setForeground(new java.awt.Color(70, 52, 35));
        chkSoloConInfo.setText("Solo días con datos");
        chkSoloConInfo.setFocusPainted(false);
        chkSoloConInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSoloConInfoActionPerformed(evt);
            }
        });
        pnlTarjeta.add(chkSoloConInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(325, 26, 150, 28));

        btnVerAnio.setBackground(new java.awt.Color(232, 178, 58));
        btnVerAnio.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnVerAnio.setForeground(new java.awt.Color(70, 52, 35));
        btnVerAnio.setText("Todo el año");
        btnVerAnio.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnVerAnio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerAnioActionPerformed(evt);
            }
        });
        pnlTarjeta.add(btnVerAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(482, 24, 108, 32));

        pnlDiasSemana.setBackground(new java.awt.Color(255, 255, 255));
        pnlTarjeta.add(pnlDiasSemana, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 62, 580, 22));

        pnlCalendario.setBackground(new java.awt.Color(255, 255, 255));
        pnlTarjeta.add(pnlCalendario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 86, 580, 210));

        pnlLeyenda.setBackground(new java.awt.Color(255, 255, 255));

        lblBaja.setText("Baja (1-2)");

        lblSinIndicador.setBackground(new java.awt.Color(214, 234, 200));
        lblSinIndicador.setText("Sin aplicaciones");

        lblMediaIndicador.setText("Media (3-5)");

        lblAltaIndicador.setText("Alta (6+)");

        javax.swing.GroupLayout pnlLeyendaLayout = new javax.swing.GroupLayout(pnlLeyenda);
        pnlLeyenda.setLayout(pnlLeyendaLayout);
        pnlLeyendaLayout.setHorizontalGroup(
            pnlLeyendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLeyendaLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(lblSinIndicador)
                .addGap(18, 18, 18)
                .addComponent(lblBaja)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblMediaIndicador)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblAltaIndicador)
                .addContainerGap(275, Short.MAX_VALUE))
        );
        pnlLeyendaLayout.setVerticalGroup(
            pnlLeyendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlLeyendaLayout.createSequentialGroup()
                .addGap(0, 4, Short.MAX_VALUE)
                .addGroup(pnlLeyendaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBaja)
                    .addComponent(lblSinIndicador)
                    .addComponent(lblMediaIndicador)
                    .addComponent(lblAltaIndicador)))
        );

        pnlTarjeta.add(pnlLeyenda, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 580, 22));

        add(pnlTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 75, 600, 326));
    }// </editor-fold>//GEN-END:initComponents

    private void cmbAnioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbAnioActionPerformed
        // Cambio de año: se filtran los registros de ese año y se vuelve a la vista de todo el año
        if (cargando || cmbAnio.getSelectedItem() == null) {
            return;
        }
        anioSel = Integer.parseInt(cmbAnio.getSelectedItem().toString());
        diaSel = null;
        refrescarAnio();
    }//GEN-LAST:event_cmbAnioActionPerformed

    private void cmbMesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMesActionPerformed
        if (cargando || cmbMes.getSelectedIndex() < 0) {
            return;
        }
        mesSel = cmbMes.getSelectedIndex() + 1;
        diaSel = null;
        dibujarCalendario();
        llenarTabla();
    }//GEN-LAST:event_cmbMesActionPerformed

    private void btnMesAntActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMesAntActionPerformed
        cambiarMes(-1);
    }//GEN-LAST:event_btnMesAntActionPerformed

    private void btnMesSigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMesSigActionPerformed
        cambiarMes(1);
    }//GEN-LAST:event_btnMesSigActionPerformed

    private void chkSoloConInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSoloConInfoActionPerformed
        dibujarCalendario();
    }//GEN-LAST:event_chkSoloConInfoActionPerformed

    private void btnVerAnioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerAnioActionPerformed
        // Quita el filtro por día: la tabla muestra todo el año en orden cronológico
        diaSel = null;
        dibujarCalendario();
        llenarTabla();
    }//GEN-LAST:event_btnVerAnioActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMesAnt;
    private javax.swing.JButton btnMesSig;
    private javax.swing.JButton btnVerAnio;
    private javax.swing.JCheckBox chkSoloConInfo;
    private javax.swing.JComboBox<String> cmbAnio;
    private javax.swing.JComboBox<String> cmbMes;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAltaIndicador;
    private javax.swing.JLabel lblAnio;
    private javax.swing.JLabel lblBaja;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblMediaIndicador;
    private javax.swing.JLabel lblMes;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblSinIndicador;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCalendario;
    private javax.swing.JPanel pnlDiasSemana;
    private javax.swing.JPanel pnlLeyenda;
    private javax.swing.JPanel pnlSubrayado;
    private javax.swing.JPanel pnlTarjeta;
    private javax.swing.JTable tblDatos;
    // End of variables declaration//GEN-END:variables
}


