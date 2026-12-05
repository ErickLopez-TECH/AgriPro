package Presentacion;

import Datos.EstructuraConsumo;
import Logica.MetodosConsumo;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author alvar
 */
public class PnlRepConsumo extends JPanel {

    private EstructuraConsumo almacen = new EstructuraConsumo();
    private MetodosConsumo misMetodos = new MetodosConsumo();

    public PnlRepConsumo() {
        initComponents();
        //--Cuando abre el panel la tabla inicia vacía
        misMetodos.limpiarConsumo();
        tblDatos.setModel(almacen.mostrarConsumo());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        pnlSubrayado = new javax.swing.JPanel();
        lblDescripcion = new javax.swing.JLabel();
        pnlTarjeta = new javax.swing.JPanel();
        lblDesde = new javax.swing.JLabel();
        lblHasta = new javax.swing.JLabel();
        btnConsultar = new javax.swing.JButton();
        dtpDesde = new com.toedter.calendar.JDateChooser();
        dtpHasta = new com.toedter.calendar.JDateChooser();

        setBackground(new java.awt.Color(247, 242, 228));
        setMaximumSize(new java.awt.Dimension(650, 630));
        setMinimumSize(new java.awt.Dimension(650, 630));
        setPreferredSize(new java.awt.Dimension(650, 540));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        jScrollPane1.setViewportBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));

        tblDatos.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cultivo", "Agroquímico", "Cantidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDatos.setFillsViewportHeight(true);
        jScrollPane1.setViewportView(tblDatos);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 185, 600, 420));

        lblTitulo.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(70, 52, 35));
        lblTitulo.setText("Reporte de Agroquímicos");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 15, 340, 30));

        pnlSubrayado.setBackground(new java.awt.Color(232, 178, 58));
        add(pnlSubrayado, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 50, 60, 4));

        lblDescripcion.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(140, 120, 95));
        lblDescripcion.setText("Consumo por cultivo en un rango de fechas");
        add(lblDescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(95, 42, -1, -1));

        pnlTarjeta.setBackground(new java.awt.Color(255, 255, 255));
        pnlTarjeta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        pnlTarjeta.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDesde.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblDesde.setForeground(new java.awt.Color(70, 52, 35));
        lblDesde.setText("Fecha inicial");
        pnlTarjeta.add(lblDesde, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 15, -1, -1));

        lblHasta.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblHasta.setForeground(new java.awt.Color(70, 52, 35));
        lblHasta.setText("Fecha final");
        pnlTarjeta.add(lblHasta, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 15, -1, -1));

        btnConsultar.setBackground(new java.awt.Color(232, 178, 58));
        btnConsultar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnConsultar.setForeground(new java.awt.Color(70, 52, 35));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lista.png"))); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        pnlTarjeta.add(btnConsultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 30, 150, 40));

        dtpDesde.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        dtpDesde.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        pnlTarjeta.add(dtpDesde, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 35, 170, 30));

        dtpHasta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(205, 195, 170)));
        dtpHasta.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        pnlTarjeta.add(dtpHasta, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 35, 170, 30));

        add(pnlTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 75, 600, 90));
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed

        if (dtpDesde.getDate() == null || dtpHasta.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar la fecha inicial y la fecha final", "Aviso Importante", JOptionPane.WARNING_MESSAGE);
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            int desde = misMetodos.convertirFecha(sdf.format(dtpDesde.getDate()));
            int hasta = misMetodos.convertirFecha(sdf.format(dtpHasta.getDate()));

            if (desde > hasta) {
                JOptionPane.showMessageDialog(null, "La fecha inicial no puede ser mayor a la fecha final", "Aviso Importante", JOptionPane.WARNING_MESSAGE);
            } else {
                misMetodos.calcularConsumo(desde, hasta);
                tblDatos.setModel(almacen.mostrarConsumo());

                if (almacen.listarConsumo().size() == 0) {
                    JOptionPane.showMessageDialog(null, "No hay aplicaciones en ese rango de fechas", "Aviso Importante", JOptionPane.WARNING_MESSAGE);
                }
            }
        }

    }//GEN-LAST:event_btnConsultarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private com.toedter.calendar.JDateChooser dtpDesde;
    private com.toedter.calendar.JDateChooser dtpHasta;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlSubrayado;
    private javax.swing.JPanel pnlTarjeta;
    private javax.swing.JTable tblDatos;
    // End of variables declaration//GEN-END:variables
}
