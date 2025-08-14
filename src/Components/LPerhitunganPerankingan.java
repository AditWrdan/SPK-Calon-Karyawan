/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Components;

import Database.DbConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author HP
 */
public class LPerhitunganPerankingan extends javax.swing.JPanel {
    private Connection connection = DbConnection.GetConnection();

    /**
     * Creates new form CK
     */
    public LPerhitunganPerankingan() {
        initComponents();
        this.showDataTables();
    }
    public void showDataTables() {
        try {
            Statement st = this.connection.createStatement();
            String query = "SELECT name, id, evaluation, HasilTes, HasilWawancara, KemampuanBidang, Kepemimpinan, HasilAkhir, Keterangan, Rank FROM final ORDER BY Rank ASC";

            ResultSet rs = st.executeQuery(query);
            DefaultTableModel tableModel = (DefaultTableModel) TPenilaianAkhir.getModel();
            tableModel.setRowCount(0);
            TableColumnModel columnModel = TPenilaianAkhir.getColumnModel();
            columnModel.getColumn(3).setPreferredWidth(100);

            
            while (rs.next()) {
                
                String id = rs.getString("id");
                String name = rs.getString("name");
                String TimPenilai = rs.getString("evaluation");
                String HasilTes = rs.getString("HasilTes");
                String HasilWawancara = rs.getString("HasilWawancara");
                String KemampuanBidang = rs.getString("KemampuanBidang");
                String Kepemimpinan = rs.getString("Kepemimpinan");
                String HasilAkhir = rs.getString("HasilAkhir");
                String Keterangan = rs.getString("Keterangan");
                String Rank = rs.getString("Rank");

                Object[] tableData = {name, id, TimPenilai, HasilTes, HasilWawancara, KemampuanBidang, Kepemimpinan, HasilAkhir, Keterangan, Rank};
                tableModel.addRow(tableData);
            }
            
             // Center the header
            DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) TPenilaianAkhir.getTableHeader().getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(JLabel.CENTER);
            for (int i = 0; i < columnModel.getColumnCount(); i++) {
                columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
            }

            // Center the table cell content
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            for (int i = 0; i < columnModel.getColumnCount(); i++) {
                columnModel.getColumn(i).setCellRenderer(centerRenderer);
            }

            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnCetak = new rojerusan.RSMaterialButtonRectangle();
        jScrollPane1 = new javax.swing.JScrollPane();
        TPenilaianAkhir = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(215, 215, 215));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 640));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/doc.png"))); // NOI18N
        jLabel2.setText(" Data Report > Nominasi");

        btnCetak.setText("Cetak Laporan");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        TPenilaianAkhir.setBackground(new java.awt.Color(51, 102, 255));
        TPenilaianAkhir.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TPenilaianAkhir.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        TPenilaianAkhir.setForeground(new java.awt.Color(204, 204, 204));
        TPenilaianAkhir.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Nama Calon", "ID", "Tim Penilai", "Hasil Tes", "Wawancara", "Kemampuan", "Kepemimpinan", "Hasil Akhir", "Keterangan", "Rank"
            }
        ));
        TPenilaianAkhir.setGridColor(new java.awt.Color(255, 255, 255));
        TPenilaianAkhir.setName(""); // NOI18N
        jScrollPane1.setViewportView(TPenilaianAkhir);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel2)
                        .addGap(531, 585, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(79, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
     try {
        String reportPath = "src/Report/ReportAkhir.jasper"; // ganti 'path' jadi 'reportPath'

        Connection connection = DbConnection.GetConnection();

        HashMap<String, Object> parameters = new HashMap<>();
        JasperPrint print = JasperFillManager.fillReport(reportPath, parameters, connection);
        JasperViewer viewer = new JasperViewer(print, false);
        viewer.setVisible(true);
        } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnCetakActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TPenilaianAkhir;
    private rojerusan.RSMaterialButtonRectangle btnCetak;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
