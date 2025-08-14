/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Components;

import Database.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author HP
 */
public class Penilaiankriteria extends javax.swing.JPanel {
    private Connection connection = DbConnection.GetConnection();
    private Map<String, String> CKaryawan = new HashMap<String, String>();
    private Map<String, String> TPenilai = new HashMap<String, String>();

    /**
     * Creates new form CK
     */
    public Penilaiankriteria() {
        initComponents();
        this.showDataTables();
        txt_Search.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { showDataTables(); }
        public void removeUpdate(DocumentEvent e) { showDataTables(); }
        public void changedUpdate(DocumentEvent e) { showDataTables(); }
        });
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        this.getCKaryawan();
        this.getTPenilai();
    }
    
    public void getTPenilai() {
        // Bersihkan ComboBox
        this.cbTPenilai.removeAllItems();
        this.cbTPenilai.addItem("Pilih Tim Penilai");
        this.TPenilai.clear(); // Bersihkan map sebelum menambah data baru

        String query = "SELECT id, name FROM evaluation";

        try (Statement st = this.connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("id");  // Ambil ID sebagai String
                String name = rs.getString("name");

                // Tambahkan ke ComboBox dan Map
                this.cbTPenilai.addItem(name);
                this.TPenilai.put(id, name);
            }
            
//            System.out.println("Data CKaryawan: " + CKaryawan); // Debugging
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Tim Penilai: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private String getTPenilaiId(String name) {
        for (Map.Entry<String, String> entry : TPenilai.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey();
            }
        }
        return null;
    }

    
    
    //CALON KARYAWAN

    public void getCKaryawan() {
        // Bersihkan ComboBox
        this.cbNamaCalon.removeAllItems();
        this.cbNamaCalon.addItem("Pilih Nama Calon");
        this.CKaryawan.clear(); // Bersihkan map sebelum menambah data baru

        String query = "SELECT id, name FROM cemployees";

        try (Statement st = this.connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                String id = rs.getString("id");  // Ambil ID sebagai String
                String name = rs.getString("name");

                // Tambahkan ke ComboBox dan Map
                this.cbNamaCalon.addItem(name);
                this.CKaryawan.put(id, name);
            }
            
//            System.out.println("Data CKaryawan: " + CKaryawan); // Debugging
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Calon Karyawan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    

    private String getCkaryawanId(String name) {
        for (Map.Entry<String, String> entry : CKaryawan.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void getDetailCkaryawan(String CkaryawanId) {
        if (CkaryawanId == null) {
            JOptionPane.showMessageDialog(null, "ID tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT p.id, p.name, p.major, e.name AS education " +
                       "FROM cemployees AS p " +
                       "JOIN education AS e ON e.id = p.education " +
                       "WHERE p.id = ?";

        try (PreparedStatement pst = this.connection.prepareStatement(query)) {
            pst.setString(1, CkaryawanId); // Gunakan setString

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String id = rs.getString("id");
                    String education = rs.getString("education");
                    String major = rs.getString("major");

                    this.txtId.setText(id);
                    this.txtPendidikan.setText(education);
                    this.txtJurusan.setText(major);
                    
//                    System.out.println("Detail Karyawan - ID: " + id + ", Education: " + education + ", Major: " + major);
                } else {
                    JOptionPane.showMessageDialog(null, "Calon karyawan tidak ditemukan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data Calon Karyawan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
      public void showDataTables() {
    try {
        Statement st = this.connection.createStatement();

        // Ambil keyword dari field pencarian
        String keyword = txt_Search.getText().trim();

        // Query dengan filter jika ada input pencarian
        String q = "SELECT id, name, TimPenilai, HasilTes, HasilWawancara, KemampuanBidang, Kepemimpinan FROM kriteria";
        if (!keyword.isEmpty()) {
            q += " WHERE name LIKE '%" + keyword + "%'";
        }

        ResultSet rs = st.executeQuery(q);

        DefaultTableModel tableModel = (DefaultTableModel) TPenilaianKriteria.getModel();
        TableColumnModel columnModel = TPenilaianKriteria.getColumnModel();

        // Set kolom jika belum diinisialisasi
        if (tableModel.getColumnCount() < 7) {
            tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Tim Penilai", "Hasil Tes", "HasilWawancara", "KemampuanBidang", "Kepemimpinan"});
        }

        tableModel.setRowCount(0); // clear data

        
        while (rs.next()) {
            String id = rs.getString("id");
            String name = rs.getString("name");
            String TPenilai = rs.getString("TimPenilai");
            String HasilTes = rs.getString("HasilTes");
            String Wawancara = rs.getString("HasilWawancara");
            String Kemampuan = rs.getString("KemampuanBidang");
            String Kepemimpinan = rs.getString("Kepemimpinan");

            Object[] tableData = {id, name, TPenilai, HasilTes, Wawancara, Kemampuan, Kepemimpinan};
            tableModel.addRow(tableData);
        }

        // Set preferensi lebar kolom jika kolom cukup
        if (columnModel.getColumnCount() > 7) {
            columnModel.getColumn(3).setPreferredWidth(300);
        }

        // Rata tengah header
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) TPenilaianKriteria.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
        }

        // Rata tengah isi tabel
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(centerRenderer);
        }

        // Sembunyikan kolom ID
        if (columnModel.getColumnCount() > 0) {
            TableColumn idColumn = columnModel.getColumn(0);
            idColumn.setMinWidth(0);
            idColumn.setMaxWidth(0);
            idColumn.setPreferredWidth(0);
        }

        rs.close();
        st.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    public void clearInputField() {
        txtId.setText("");
        txtPendidikan.setText("");
        txtJurusan.setText("");
        txtHasilTes.setText("");
        txtHasilWawancara.setText("");
        txtKemampuanBidang.setText("");
        txtKepemimpinan.setText("");

    }
    
    public void clearDataTables() {
        DefaultTableModel tableModel = (DefaultTableModel) TPenilaianKriteria.getModel();
        tableModel.setRowCount(0);
    }
    
//    public int getPositionId(String name) {
//        for (Map.Entry<Integer, String> entry : positions.entrySet()) {
//            if (entry.getValue().equals(name)) {
//                return entry.getKey(); 
//            }
//        }
//        
//        return 0;
//    }
    
    void bersih(){
        txt_Search.setText("Pencarian");
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtPendidikan = new javax.swing.JTextField();
        btnSave = new rojerusan.RSMaterialButtonRectangle();
        btnEdit = new rojerusan.RSMaterialButtonRectangle();
        btnReset = new rojerusan.RSMaterialButtonRectangle();
        btnDelete = new rojerusan.RSMaterialButtonRectangle();
        jLabel6 = new javax.swing.JLabel();
        cbNamaCalon = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txt_Search = new javax.swing.JTextField();
        txtJurusan = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cbTPenilai = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtHasilTes = new javax.swing.JTextField();
        txtHasilWawancara = new javax.swing.JTextField();
        txtKemampuanBidang = new javax.swing.JTextField();
        txtKepemimpinan = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TPenilaianKriteria = new javax.swing.JTable();

        jTable1.setBackground(new java.awt.Color(51, 102, 255));
        jTable1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jTable1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nama Calon", "Tim Penilai", "Hasil Tes", "Hasil Wawancara", "Kemampuan Bidang", "Kepemimpinan"
            }
        ));
        jTable1.setGridColor(new java.awt.Color(255, 255, 255));
        jTable1.setName(""); // NOI18N
        jScrollPane1.setViewportView(jTable1);

        setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(215, 215, 215));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 640));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/assesment.png"))); // NOI18N
        jLabel2.setText(" Data Transaction > Penilaian Kriteria");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("Nama Calon");

        txtPendidikan.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtPendidikan.setForeground(new java.awt.Color(51, 51, 51));
        txtPendidikan.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtPendidikan.setText("  ");
        txtPendidikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPendidikanActionPerformed(evt);
            }
        });

        btnSave.setText("SAVE");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnReset.setText("CLEAR");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(204, 0, 0));
        btnDelete.setText("DELETE");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 51, 51));
        jLabel6.setText("Pendidikan");

        cbNamaCalon.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbNamaCalon.setForeground(new java.awt.Color(51, 51, 51));
        cbNamaCalon.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbNamaCalonItemStateChanged(evt);
            }
        });
        cbNamaCalon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbNamaCalonActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/search (2).png"))); // NOI18N

        txt_Search.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txt_Search.setForeground(new java.awt.Color(102, 102, 102));
        txt_Search.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txt_Search.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txt_Search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_SearchFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_SearchFocusLost(evt);
            }
        });
        txt_Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_Search, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addComponent(txt_Search, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        txtJurusan.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtJurusan.setForeground(new java.awt.Color(51, 51, 51));
        txtJurusan.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtJurusan.setText("  ");
        txtJurusan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJurusanActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("Jurusan");

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 51, 51));
        jLabel9.setText("Tim Penilaian");

        cbTPenilai.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbTPenilai.setForeground(new java.awt.Color(51, 51, 51));
        cbTPenilai.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbTPenilaiItemStateChanged(evt);
            }
        });
        cbTPenilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTPenilaiActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 112, 192), 2));

        jLabel4.setBackground(new java.awt.Color(102, 102, 102));
        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Hasil Tes");

        jLabel5.setBackground(new java.awt.Color(51, 51, 51));
        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Hasil Wawancara");

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 51, 51));
        jLabel10.setText("Kemampuan Bidang");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 51, 51));
        jLabel11.setText("Kepemimpinan");

        txtHasilTes.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtHasilTes.setForeground(new java.awt.Color(102, 102, 102));
        txtHasilTes.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtHasilTes.setText("0-100");
        txtHasilTes.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtHasilTesFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtHasilTesFocusLost(evt);
            }
        });
        txtHasilTes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHasilTesActionPerformed(evt);
            }
        });

        txtHasilWawancara.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtHasilWawancara.setForeground(new java.awt.Color(102, 102, 102));
        txtHasilWawancara.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtHasilWawancara.setText("0-100");
        txtHasilWawancara.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtHasilWawancaraFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtHasilWawancaraFocusLost(evt);
            }
        });
        txtHasilWawancara.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHasilWawancaraActionPerformed(evt);
            }
        });

        txtKemampuanBidang.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtKemampuanBidang.setForeground(new java.awt.Color(102, 102, 102));
        txtKemampuanBidang.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtKemampuanBidang.setText("0-100");
        txtKemampuanBidang.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtKemampuanBidangFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtKemampuanBidangFocusLost(evt);
            }
        });
        txtKemampuanBidang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKemampuanBidangActionPerformed(evt);
            }
        });

        txtKepemimpinan.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        txtKepemimpinan.setForeground(new java.awt.Color(102, 102, 102));
        txtKepemimpinan.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtKepemimpinan.setText("0-100");
        txtKepemimpinan.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtKepemimpinanFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtKepemimpinanFocusLost(evt);
            }
        });
        txtKepemimpinan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKepemimpinanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKepemimpinan, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                            .addComponent(txtHasilTes, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(42, 42, 42))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtHasilWawancara, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtKemampuanBidang, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addContainerGap()))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtHasilTes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtHasilWawancara, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKemampuanBidang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtKepemimpinan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 51, 51));
        jLabel12.setText("ID");

        txtId.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtId.setForeground(new java.awt.Color(51, 51, 51));
        txtId.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtId.setText("  ");
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jPanel4.setForeground(new java.awt.Color(51, 51, 51));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Keterangan!");

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("> 100 (Sangat Baik)");

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("> 75 (Baik)");

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(102, 102, 102));
        jLabel15.setText("> 50 (Cukup)");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("> 30 (Kurang)");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel13)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jLabel16))
                .addContainerGap())
        );

        TPenilaianKriteria.setBackground(new java.awt.Color(51, 102, 255));
        TPenilaianKriteria.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TPenilaianKriteria.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        TPenilaianKriteria.setForeground(new java.awt.Color(204, 204, 204));
        TPenilaianKriteria.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Tim Penilai", "Hasil Tes", "Hasil Wawancara", "Kemampuan Bidang", "Kepemimpinan"
            }
        ));
        TPenilaianKriteria.setAutoscrolls(false);
        TPenilaianKriteria.setGridColor(new java.awt.Color(255, 255, 255));
        TPenilaianKriteria.setName(""); // NOI18N
        TPenilaianKriteria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TPenilaianKriteriaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(TPenilaianKriteria);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(146, 146, 146)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbNamaCalon, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(18, 18, 18)
                                .addComponent(cbTPenilai, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(75, 75, 75))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(158, 158, 158)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbTPenilai, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel3)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbNamaCalon, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtPendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPendidikanActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
String id = txtId.getText();
String pendidikan = txtPendidikan.getText();
String jurusan = txtJurusan.getText();
String HTes = txtHasilTes.getText();
String HWawancara = txtHasilWawancara.getText();
String KBidang = txtKemampuanBidang.getText();
String Kpemimpinan = txtKepemimpinan.getText();
String NCalon = (String) cbNamaCalon.getSelectedItem();
String TPenilai = (String) cbTPenilai.getSelectedItem(); // Gunakan Nama, bukan ID

// Validasi input agar tidak ada yang kosong
if ( id.isEmpty() || NCalon.isEmpty() || pendidikan.isEmpty() || jurusan.isEmpty() ||
    TPenilai.isEmpty() || HTes.isEmpty() || HWawancara.isEmpty() || KBidang.isEmpty() || Kpemimpinan.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE);
    return;
}

// Mengambil ID dari calon karyawan
String NCalonId = this.getCkaryawanId(NCalon); 

// Debugging: Cetak nilai untuk memastikan tidak ada yang null
//System.out.println("ID Calon Karyawan: " + NCalonId);
//System.out.println("Nama Tim Penilai: " + TPenilai); // Pastikan nama bukan ID
//System.out.println("Pendidikan: " + pendidikan);
//System.out.println("Jurusan: " + jurusan);
//System.out.println("Hasil Tes: " + HTes);
//System.out.println("Hasil Wawancara: " + HWawancara);
//System.out.println("Kemampuan Bidang: " + KBidang);
//System.out.println("Kepemimpinan: " + Kpemimpinan);

// Query untuk memasukkan data ke dalam tabel 'kriteria' dengan nama tim penilai
String query = "INSERT INTO kriteria ( id,name, education, major, HasilTes, HasilWawancara, KemampuanBidang, Kepemimpinan, TimPenilai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";

try (PreparedStatement statement = connection.prepareStatement(query)) {
    statement.setString(1, id); 
    statement.setString(2, NCalon);    // Nama Calon
    statement.setString(3, pendidikan);
    statement.setString(4, jurusan);
    statement.setString(5, HTes);
    statement.setString(6, HWawancara);
    statement.setString(7, KBidang);
    statement.setString(8, Kpemimpinan);
    statement.setString(9, TPenilai);  // Simpan Nama Tim Penilai (Bukan ID)

    int rowsAffected = statement.executeUpdate();

    if (rowsAffected > 0) {
        JOptionPane.showMessageDialog(this, "Berhasil menyimpan data!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        this.clearInputField();
        this.clearDataTables();
        this.showDataTables();
    } else {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data.", "Error", JOptionPane.ERROR_MESSAGE);
    }
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}


    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        String id = txtId.getText();
        String pendidikan = txtPendidikan.getText();
        String jurusan = txtJurusan.getText();
        String hasilTes = txtHasilTes.getText();
        String hasilWawancara = txtHasilWawancara.getText();
        String kemampuanBidang = txtKemampuanBidang.getText();
        String kepemimpinan = txtKepemimpinan.getText();
        String NCalon = cbNamaCalon.getSelectedItem().toString();
        String TPenilai = cbTPenilai.getSelectedItem().toString();

        if (NCalon.isEmpty() || id.isEmpty() || pendidikan.isEmpty() || jurusan.isEmpty() || TPenilai.isEmpty() || hasilTes.isEmpty() || hasilWawancara.isEmpty() || kemampuanBidang.isEmpty() || kepemimpinan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }

//        String NCalonId = this.getCkaryawanId(NCalon);
//        String TPenilaiId = this.getTPenilaiId(TPenilai);

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin mengubah?", "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE kriteria \n" +
                         "SET name = ?, education = ?, major = ?, TimPenilai = ?, HasilTes = ?, \n" +
                         "HasilWawancara = ?, KemampuanBidang = ?, Kepemimpinan = ? \n" +
                         "WHERE id = ?";
            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, NCalon);
                preparedStatement.setString(2, pendidikan);
                preparedStatement.setString(3, jurusan);
                preparedStatement.setString(4, TPenilai);
                preparedStatement.setInt(5, Integer.parseInt(hasilTes));
                preparedStatement.setInt(6, Integer.parseInt(hasilWawancara));
                preparedStatement.setInt(7, Integer.parseInt(kemampuanBidang));
                preparedStatement.setInt(8, Integer.parseInt(kepemimpinan));
                preparedStatement.setString(9, id);

                preparedStatement.executeUpdate();

                preparedStatement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                JOptionPane.showMessageDialog(this, "Berhasil ubah!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                this.clearDataTables();
                this.showDataTables();
                this.clearInputField();
                btnEdit.setEnabled(false);
                btnDelete.setEnabled(false);
                btnSave.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
     cbTPenilai.setSelectedIndex(0);
     cbNamaCalon.setSelectedIndex(0);
     this.clearInputField();
     txtId.setEditable(true);
     TPenilaianKriteria.clearSelection();
     btnSave.setEnabled(true);
     btnEdit.setEnabled(false);
     btnDelete.setEnabled(false);
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
    int selectedRow = TPenilaianKriteria.getSelectedRow();

    // Cek apakah ada baris yang dipilih
    if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
    return;
    }

    // Ambil ID dari tabel (pastikan indeks kolom ID benar)
    Object idObj = TPenilaianKriteria.getValueAt(selectedRow, 0); // Sesuaikan indeks jika perlu
    if (idObj == null) {
    JOptionPane.showMessageDialog(this, "ID tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
    return;
    }

    String CKid = idObj.toString(); // Konversi ke string untuk memastikan tidak null
//    System.out.println("ID yang dihapus: " + CKid); // Debugging

// Konfirmasi penghapusan
int confirm = JOptionPane.showConfirmDialog(this, "Hapus Data Kriteria " + CKid + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
if (confirm == JOptionPane.YES_OPTION) {   
    String sql = "DELETE FROM kriteria WHERE id = ?";

    try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        // Jika ID bertipe Integer di database, gunakan setInt
        try {
            int idInt = Integer.parseInt(CKid);
            preparedStatement.setInt(1, idInt);
        } catch (NumberFormatException e) {
            preparedStatement.setString(1, CKid);
        }

        int rowsAffected = preparedStatement.executeUpdate();
//        System.out.println("Rows affected: " + rowsAffected); // Debugging

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Berhasil menghapus data!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            
            // Reset UI
            btnSave.setEnabled(true);
            btnEdit.setEnabled(false);
            btnReset.setEnabled(true);
            btnDelete.setEnabled(false);
            
            this.clearInputField();
            this.clearDataTables();
            this.showDataTables();

            // Pastikan kolom ID bisa diinput lagi
            txtId.setEnabled(true);
            txtId.setEditable(true);
            txtId.requestFocus();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data. Data mungkin tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace(); // Debugging untuk melihat error di console
    }
}

    }//GEN-LAST:event_btnDeleteActionPerformed

    private void cbNamaCalonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbNamaCalonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbNamaCalonActionPerformed

    private void txt_SearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusGained
   
    }//GEN-LAST:event_txt_SearchFocusGained

    private void txt_SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusLost
    
    }//GEN-LAST:event_txt_SearchFocusLost

    private void txt_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SearchActionPerformed

    private void txtJurusanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJurusanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJurusanActionPerformed

    private void cbTPenilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTPenilaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTPenilaiActionPerformed

    private void txtHasilTesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHasilTesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHasilTesActionPerformed

    private void txtHasilWawancaraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHasilWawancaraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHasilWawancaraActionPerformed

    private void txtKemampuanBidangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKemampuanBidangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKemampuanBidangActionPerformed

    private void txtKepemimpinanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKepemimpinanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKepemimpinanActionPerformed

    private void txtHasilTesFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtHasilTesFocusGained
    String HTes= txtHasilTes.getText();
        if (HTes.equals("0-100")){
            txtHasilTes.setText("");
        }
    }//GEN-LAST:event_txtHasilTesFocusGained

    private void txtHasilTesFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtHasilTesFocusLost
    String HTes= txtHasilTes.getText();
        if (HTes.equals("") || HTes.equals("0-100")){
            txtHasilTes.setText("0-100");
        }
    }//GEN-LAST:event_txtHasilTesFocusLost

    private void txtHasilWawancaraFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtHasilWawancaraFocusGained
     String HasilWawancara= txtHasilWawancara.getText();
        if (HasilWawancara.equals("0-100")){
            txtHasilWawancara.setText("");
        }
    }//GEN-LAST:event_txtHasilWawancaraFocusGained

    private void txtHasilWawancaraFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtHasilWawancaraFocusLost
    String HasilWawancara= txtHasilWawancara.getText();
        if (HasilWawancara.equals("") || HasilWawancara.equals("0-100")){
            txtHasilWawancara.setText("0-100");
        }
    }//GEN-LAST:event_txtHasilWawancaraFocusLost

    private void txtKemampuanBidangFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKemampuanBidangFocusGained
    String KemampuanBidang= txtKemampuanBidang.getText();
        if (KemampuanBidang.equals("0-100")){
            txtKemampuanBidang.setText("");
        }
    }//GEN-LAST:event_txtKemampuanBidangFocusGained

    private void txtKemampuanBidangFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKemampuanBidangFocusLost
    String KemampuanBidan= txtKemampuanBidang.getText();
        if (KemampuanBidan.equals("") || KemampuanBidan.equals("0-100")){
            txtKemampuanBidang.setText("0-100");
        }
    }//GEN-LAST:event_txtKemampuanBidangFocusLost

    private void txtKepemimpinanFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKepemimpinanFocusGained
    String KPeminpinan= txtKepemimpinan.getText();
        if (KPeminpinan.equals("0-100")){
            txtKepemimpinan.setText("");
        }
    }//GEN-LAST:event_txtKepemimpinanFocusGained

    private void txtKepemimpinanFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtKepemimpinanFocusLost
    String KPeminpinan= txtKepemimpinan.getText();
        if (KPeminpinan.equals("") || KPeminpinan.equals("0-100")){
            txtKepemimpinan.setText("0-100");
        }
    }//GEN-LAST:event_txtKepemimpinanFocusLost

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void cbNamaCalonItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbNamaCalonItemStateChanged
       if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            String selectedName = this.cbNamaCalon.getSelectedItem().toString();
            
            if (!selectedName.equals("Pilih Nama Calon")) {
                String CkaryawanId = this.getCkaryawanId(selectedName);
                if (CkaryawanId != null) {
                    this.getDetailCkaryawan(CkaryawanId);
                } else {
                    JOptionPane.showMessageDialog(null, "ID tidak ditemukan untuk Calon Karyawan ini.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_cbNamaCalonItemStateChanged

    private void TPenilaianKriteriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TPenilaianKriteriaMouseClicked
        txtId.setEditable(false);
        btnSave.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnReset.setEnabled(true);

        txtId.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 2).toString());
        txtPendidikan.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 4).toString());
        txtJurusan.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 2).toString());
        txtHasilTes.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 3).toString());
        txtHasilWawancara.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 4).toString());
        txtKemampuanBidang.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 5).toString());
        txtKepemimpinan.setText(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 6).toString());
        cbNamaCalon.setSelectedItem(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 1).toString()); 
        cbTPenilai.setSelectedItem(TPenilaianKriteria.getValueAt(TPenilaianKriteria.getSelectedRow(), 2).toString());  
    }//GEN-LAST:event_TPenilaianKriteriaMouseClicked

    private void cbTPenilaiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbTPenilaiItemStateChanged
//    if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
//            String selectedName = this.cbTPenilai.getSelectedItem().toString();
//            
//            if (!selectedName.equals("Pilih Tim Penilai")) {
//                String TPenilaiId = this.getTPenilaiId(selectedName);
//                if (TPenilaiId != null) {
//                    this.getDetailCkaryawan(TPenilaiId);
//                } else {
//                    JOptionPane.showMessageDialog(null, "ID tidak ditemukan untuk Tim Penilai ini.", "Error", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        }
    }//GEN-LAST:event_cbTPenilaiItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TPenilaianKriteria;
    private rojerusan.RSMaterialButtonRectangle btnDelete;
    private rojerusan.RSMaterialButtonRectangle btnEdit;
    private rojerusan.RSMaterialButtonRectangle btnReset;
    private rojerusan.RSMaterialButtonRectangle btnSave;
    private javax.swing.JComboBox<String> cbNamaCalon;
    private javax.swing.JComboBox<String> cbTPenilai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtHasilTes;
    private javax.swing.JTextField txtHasilWawancara;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtJurusan;
    private javax.swing.JTextField txtKemampuanBidang;
    private javax.swing.JTextField txtKepemimpinan;
    private javax.swing.JTextField txtPendidikan;
    private javax.swing.JTextField txt_Search;
    // End of variables declaration//GEN-END:variables
}
