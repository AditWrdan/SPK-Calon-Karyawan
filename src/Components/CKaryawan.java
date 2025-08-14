package Components;
import Database.DbConnection;
import java.awt.Cursor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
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
public class CKaryawan extends javax.swing.JPanel {
    private Connection connection = DbConnection.GetConnection();
    private Map<Integer, String> pendidikans = new HashMap<>();
    
   
    public CKaryawan() {
        initComponents();
        this.showDataTables();
        txt_Search.getDocument().addDocumentListener(new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { showDataTables(); }
        public void removeUpdate(DocumentEvent e) { showDataTables(); }
        public void changedUpdate(DocumentEvent e) { showDataTables(); }
    });
        this.showEducationCEmployee();
        
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnReset.setEnabled(false);   
        
    }
    

    public void showEducationCEmployee() {
        String query = "SELECT id, name FROM education";
        
        try {
            Statement stmt = this.connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            pendidikans.clear();

            while (rs.next()) {
                int id = rs.getInt("id");
                String position = rs.getString("name");
                pendidikans.put(id, position);
                cbpendidikan.addItem(position);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void showDataTables() {
    try {
        String keyword = txt_Search.getText().trim(); // Ambil teks pencarian dari txt_Search
        Statement st = this.connection.createStatement();
        
        String q = "SELECT e.id, e.name, e.address, e.major, p.name as education_name " +
                   "FROM cemployees as e " +
                   "JOIN education as p ON p.id = e.education " +
                   "WHERE e.id LIKE '%" + keyword + "%' " +
                   "OR e.name LIKE '%" + keyword + "%' " +
                   "OR e.address LIKE '%" + keyword + "%' " +
                   "OR e.major LIKE '%" + keyword + "%' " +
                   "OR p.name LIKE '%" + keyword + "%'";

        ResultSet rs = st.executeQuery(q);

        DefaultTableModel tableModel = (DefaultTableModel) CKtable.getModel();
        tableModel.setRowCount(0);
        TableColumnModel columnModel = CKtable.getColumnModel();
        columnModel.getColumn(4).setPreferredWidth(100);

        int nomor = 0;
        while (rs.next()) {
            nomor++;
            String id = rs.getString("id");
            String name = rs.getString("name");
            String alamat = rs.getString("address");
            String education = rs.getString("education_name");
            String jurusan = rs.getString("major");

            Object[] tableData = {nomor, id, name, alamat, education, jurusan};
            tableModel.addRow(tableData);
        }

        // Center the header
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) CKtable.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
        }

        // Center the cell content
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

    
    public void clearInputField() {
        txtid.setText("");
        txtname.setText("");
        txtalamat.setText("");
        txtjurusan.setText("");
    }
    
    public void clearDataTables() {
        DefaultTableModel tableModel = (DefaultTableModel) CKtable.getModel();
        tableModel.setRowCount(0);
    }
    
    public int getPositionId(String name) {
        for (Map.Entry<Integer, String> entry : pendidikans.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey(); 
            }
        }
        
        return 0;
    }
    
    void bersih(){
        txt_Search.setText("Pencarian");
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        CKtable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txtjurusan = new javax.swing.JTextField();
        btnSave = new rojerusan.RSMaterialButtonRectangle();
        btnEdit = new rojerusan.RSMaterialButtonRectangle();
        btnReset = new rojerusan.RSMaterialButtonRectangle();
        btnDelete = new rojerusan.RSMaterialButtonRectangle();
        jLabel7 = new javax.swing.JLabel();
        txtalamat = new javax.swing.JTextField();
        cbpendidikan = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        btnSearch = new javax.swing.JLabel();
        txt_Search = new javax.swing.JTextField();
        txtname = new javax.swing.JTextField();

        setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(215, 215, 215));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 640));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/CK.png"))); // NOI18N
        jLabel2.setText(" Data Master > Data Calon Karyawan");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("ID");

        txtid.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtid.setForeground(new java.awt.Color(51, 51, 51));
        txtid.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("Nama");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Pendidikan");

        CKtable.setBackground(new java.awt.Color(51, 102, 255));
        CKtable.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        CKtable.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        CKtable.setForeground(new java.awt.Color(204, 204, 204));
        CKtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "No", "ID", "Nama", "Alamat", "Pendidikan", "Jurusan"
            }
        ));
        CKtable.setGridColor(new java.awt.Color(255, 255, 255));
        CKtable.setName(""); // NOI18N
        CKtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CKtableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(CKtable);

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Jurusan");

        txtjurusan.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtjurusan.setForeground(new java.awt.Color(51, 51, 51));
        txtjurusan.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtjurusan.setCaretColor(new java.awt.Color(51, 51, 51));
        txtjurusan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtjurusanActionPerformed(evt);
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

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("Alamat");

        txtalamat.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtalamat.setForeground(new java.awt.Color(51, 51, 51));
        txtalamat.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtalamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtalamatActionPerformed(evt);
            }
        });

        cbpendidikan.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbpendidikan.setForeground(new java.awt.Color(51, 51, 51));
        cbpendidikan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbpendidikanItemStateChanged(evt);
            }
        });
        cbpendidikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbpendidikanActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/foto/search (2).png"))); // NOI18N
        btnSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSearchMouseClicked(evt);
            }
        });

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
                .addComponent(btnSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_Search, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addComponent(txt_Search, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        txtname.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        txtname.setForeground(new java.awt.Color(51, 51, 51));
        txtname.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnameActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel7))
                                .addGap(66, 66, 66)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtalamat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(8, 8, 8)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGap(71, 71, 71)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel5)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtjurusan, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel4)
                                                .addGap(30, 30, 30)
                                                .addComponent(cbpendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                        .addGap(0, 101, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(cbpendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtjurusan, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtalamat, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtidActionPerformed

    private void txtjurusanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtjurusanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtjurusanActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String id = txtid.getText();
        String nama = txtname.getText();
        String pendidikan = cbpendidikan.getSelectedItem().toString();
        String alamat = txtalamat.getText();
        String jurusan = txtjurusan.getText();

        if (id.isEmpty() || nama.isEmpty() || alamat.isEmpty() || pendidikan.isEmpty() || jurusan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }

        int pendidikanId = this.getPositionId(pendidikan);

        String query = "INSERT INTO cemployees (id, name, address, education, major) VALUES (?, ?, ?, ?, ?);";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, id);
            statement.setString(2, nama);
            statement.setString(3, alamat);
            statement.setInt(4, pendidikanId);
            statement.setString(5, jurusan);

            int rowsAffected = statement.executeUpdate(); // Menggunakan executeUpdate()

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Berhasil simpan!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                btnReset.setEnabled(false);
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
        String id = txtid.getText();
        String nama = txtname.getText();
        String pendidikan = cbpendidikan.getSelectedItem().toString();
        String alamat = txtalamat.getText();
        String jurusan = txtjurusan.getText();

        if (id.isEmpty() || nama.isEmpty() || alamat.isEmpty() || pendidikan.isEmpty() || jurusan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mohon isi semua field", "Error", JOptionPane.ERROR_MESSAGE, null);
            return;
        }

        int pendidikanId = this.getPositionId(pendidikan);

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin mengubah?", "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE cemployees SET name = ?, address = ?, education = ?, major = ? WHERE id = ?";
            

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, nama);
                preparedStatement.setString(2, alamat);
                preparedStatement.setInt(3, pendidikanId);
                preparedStatement.setString(4, jurusan);
                preparedStatement.setString(5, id);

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
                btnReset.setEnabled(false);
                btnSave.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        this.clearInputField();
        txtid.setEditable(true);
        CKtable.clearSelection();
        btnSave.setEnabled(true);
        btnEdit.setEnabled(false);
        btnReset.setEnabled(false);
        btnDelete.setEnabled(false);
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
       int selectedRow = CKtable.getSelectedRow();
    
    // Cek apakah ada baris yang dipilih
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Ambil ID dari tabel (pastikan kolom ID benar)
    String CKid = CKtable.getValueAt(selectedRow, 1).toString(); // Ganti 1 jika ID ada di kolom lain
    String name = txtname.getText();

    int confirm = JOptionPane.showConfirmDialog(this, "Hapus Data Calon karyawan " + name + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {   
        String sql = "DELETE FROM cemployees WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, CKid); // Gunakan setInt jika id adalah integer
            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Berhasil hapus!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                
                // Reset UI
                btnSave.setEnabled(true);
                btnEdit.setEnabled(false);
                btnReset.setEnabled(true);
                btnDelete.setEnabled(false);
                
                this.clearInputField();
                this.clearDataTables();
                this.showDataTables();

                // Pastikan kolom ID bisa diinput lagi
                txtid.setEnabled(true);
                txtid.setEditable(true);
                txtid.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtalamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtalamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtalamatActionPerformed

    private void cbpendidikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbpendidikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbpendidikanActionPerformed

    private void cbpendidikanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbpendidikanItemStateChanged
    
    }//GEN-LAST:event_cbpendidikanItemStateChanged

    private void CKtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CKtableMouseClicked
        txtid.setEditable(false);
        btnSave.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnReset.setEnabled(true);

        txtid.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 1).toString());
        txtname.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 2).toString());
        txtalamat.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 3).toString());
        cbpendidikan.setSelectedItem(CKtable.getValueAt(CKtable.getSelectedRow(), 4).toString());
        txtjurusan.setText(CKtable.getValueAt(CKtable.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_CKtableMouseClicked

    private void txt_SearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusGained
    
    }//GEN-LAST:event_txt_SearchFocusGained

    private void txt_SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusLost
    
    }//GEN-LAST:event_txt_SearchFocusLost

    private void txt_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SearchActionPerformed

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

    private void btnSearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSearchMouseClicked
    
    }//GEN-LAST:event_btnSearchMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable CKtable;
    private rojerusan.RSMaterialButtonRectangle btnDelete;
    private rojerusan.RSMaterialButtonRectangle btnEdit;
    private rojerusan.RSMaterialButtonRectangle btnReset;
    private rojerusan.RSMaterialButtonRectangle btnSave;
    private javax.swing.JLabel btnSearch;
    private javax.swing.JComboBox<String> cbpendidikan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txt_Search;
    private javax.swing.JTextField txtalamat;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtjurusan;
    private javax.swing.JTextField txtname;
    // End of variables declaration//GEN-END:variables
}