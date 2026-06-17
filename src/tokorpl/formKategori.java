package tokorpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class formKategori extends javax.swing.JDialog {
    
    private PreparedStatement ps;
    private ResultSet rs;
    private final Connection konDB;
    DefaultTableModel tabelModel;
    private TableModel getModelKategori;
    
    public formKategori() {
       
        initComponents();
        konDB = KelasKoneksi.koneksiDB();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton1 = new javax.swing.JToggleButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtNAMA = new java.awt.TextField();
        txtID = new java.awt.TextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKATEGORI = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        txtSEARCH = new java.awt.TextField();
        btnUPDATE = new javax.swing.JButton();
        btnCANCEL = new javax.swing.JButton();
        btnADD = new javax.swing.JButton();
        btnDELETE = new javax.swing.JButton();

        jToggleButton1.setText("jToggleButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel3.setText("ID KATEGORI");

        jPanel1.setBackground(new java.awt.Color(0, 204, 255));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setText("FORM KATEGORI");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(313, 313, 313)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(21, 21, 21))
        );

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("NAMA KATEGORI");

        txtNAMA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNAMAActionPerformed(evt);
            }
        });

        tblKATEGORI.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "ID", "KATEGORI"
            }
        ));
        tblKATEGORI.setToolTipText("");
        tblKATEGORI.setEditingColumn(1);
        tblKATEGORI.setEditingRow(1);
        tblKATEGORI.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKATEGORIMouseClicked(evt);
            }
        });
        tblKATEGORI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tblKATEGORIKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblKATEGORI);

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setText("Search");

        txtSEARCH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSEARCHActionPerformed(evt);
            }
        });
        txtSEARCH.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSEARCHKeyReleased(evt);
            }
        });

        btnUPDATE.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnUPDATE.setText("UPDATE");
        btnUPDATE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUPDATEActionPerformed(evt);
            }
        });

        btnCANCEL.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        btnCANCEL.setForeground(new java.awt.Color(255, 0, 0));
        btnCANCEL.setText("CANCEL");
        btnCANCEL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCANCELActionPerformed(evt);
            }
        });

        btnADD.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        btnADD.setText("ADD");
        btnADD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnADDActionPerformed(evt);
            }
        });

        btnDELETE.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        btnDELETE.setForeground(new java.awt.Color(204, 0, 0));
        btnDELETE.setText("DELETE");
        btnDELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDELETEActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtNAMA, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(21, 21, 21)
                                .addComponent(jLabel4)
                                .addGap(2, 2, 2)
                                .addComponent(txtSEARCH, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jScrollPane1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCANCEL, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUPDATE, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnADD, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnADD)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUPDATE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCANCEL)
                        .addGap(7, 7, 7)
                        .addComponent(btnDELETE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNAMA, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(txtSEARCH, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 136, Short.MAX_VALUE))))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    //2
    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tblKATEGORI.setModel (getModelKategori());
        txtID.setEditable(false);
    }//GEN-LAST:event_formWindowOpened

    //5
    private void tblKATEGORIMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKATEGORIMouseClicked
        txtID.setText(tabelModel.getValueAt (tblKATEGORI.getSelectedRow(),0).toString());
        tampilData();
    }//GEN-LAST:event_tblKATEGORIMouseClicked

    //6
    private void btnCANCELActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCANCELActionPerformed
        clearData();
    }//GEN-LAST:event_btnCANCELActionPerformed

    //8
    private void btnADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnADDActionPerformed
        addData();
        tblKATEGORI.setModel (getModelKategori());
        clearData();
        
    }//GEN-LAST:event_btnADDActionPerformed

    //12
    private void btnDELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDELETEActionPerformed
       int jawab = JOptionPane.showConfirmDialog(null,"APAKAH YAKIN HAPUS DATA?", "Confirm", JOptionPane.YES_NO_CANCEL_OPTION);
       if(jawab == JOptionPane.YES_OPTION){
           Delete();
       }
        tblKATEGORI.setModel (getModelKategori());
    }//GEN-LAST:event_btnDELETEActionPerformed

    //10
    private void btnUPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUPDATEActionPerformed
        updateData();
        tblKATEGORI.setModel (getModelKategori());
        clearData();
    }//GEN-LAST:event_btnUPDATEActionPerformed

    //15
    private void tblKATEGORIKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblKATEGORIKeyReleased
        if(txtSEARCH.getText(). trim(). equals("")){
            tblKATEGORI.setModel (getModelKategori());
        }else{
            tblKATEGORI.setModel(getModelSearch(txtSEARCH.getText()));                                                             
        }
    }//GEN-LAST:event_tblKATEGORIKeyReleased

    private void txtSEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSEARCHActionPerformed
       
    }//GEN-LAST:event_txtSEARCHActionPerformed
    //14
    private void txtSEARCHKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSEARCHKeyReleased
       if (txtSEARCH.getText(). trim().equals("")){
          tblKATEGORI.setModel(getModelKategori);
       }else{
           tblKATEGORI.setModel(getModelSearch (txtSEARCH.getText()));
       }
    }//GEN-LAST:event_txtSEARCHKeyReleased

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_formMouseClicked

    private void txtNAMAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNAMAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNAMAActionPerformed

    //1
    public DefaultTableModel getModelKategori(){
        
        Object [][] data = null;
        
        try {
            String query = "SELECT * FROM kategori";
            
            ps = konDB.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            rs = ps.executeQuery();
            rs.last();
            int i = rs.getRow();
            rs.beforeFirst();
            
            data = new Object [i][2];
            i = 0;
            
            while (rs.next()){
                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("nama");
                i++;
                
            }
            
        } catch (SQLException e) {
            System.out.println("model kategori error" +e.getMessage());
        }
        String[] judulTabel = {"ID", "NAMA KATEGORI"};
        tabelModel = new DefaultTableModel(data, judulTabel);
        return tabelModel;
    }
    
    //3
    public void clearData(){
        txtID.setText("");
        txtNAMA.setText("");
        txtSEARCH.setText("");
    }
    
    //4
    public void tampilData(){
        try {
            String query = "SELECT * FROM kategori WHERE id=?";
            ps = konDB.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(1,txtID.getText());
            rs = ps.executeQuery();
            
            if (rs.next()){
                txtNAMA.setText(rs.getString ("nama"));
            }else{
                clearData();
            }
            
        }catch (SQLException e){
            System.out.println("Tampil Data Error "+e.getMessage());
        }
    }
    
    //7
    public void addData(){
        try{
            String query = "INSERT INTO kategori VALUES (?,?)";
            ps = konDB.prepareStatement(query,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(1, null);
            ps.setString(2, txtNAMA.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "add data sukses");
            
        }catch(SQLException e){
            System.out.println("add error"+e.getMessage());
            JOptionPane.showMessageDialog(null, "add data gagal dan tidak sukses");
        }
    }
    
    //9
     public void updateData(){
        try{
            String query = "UPDATE kategori SET nama=? WHERE id=?";
            ps = konDB.prepareStatement(query,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(2, txtID.getText());
            ps.setString(1, txtNAMA.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Update data sukses");
            
        }catch(SQLException e){
            System.out.println("update error"+e.getMessage());
            JOptionPane.showMessageDialog(null, "upddate data gagal dan tidak sukses");
        }
    }
    
    //11
    public void Delete(){
        try{
            String query = "DELETE FROM kategori where id=?";
            ps = konDB.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(1, txtID.getText());
            ps.executeUpdate();
            
            
        }catch (SQLException e){
            System.out.println("hapus data berhasill"+e.getMessage());
            JOptionPane.showMessageDialog(null, "add data gagal dan tidak sukses");
        }
    }
    
    //13
    public DefaultTableModel getModelSearch(String cari){
        Object [] [] data = null;
        
        try{
            String query = "SELECT * FROM kategori WHERE id LIKE? OR nama LIKE?";
            ps = konDB.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(1, "%" +cari +"%");
            ps.setString(2, "%" +cari +"%");
            rs = ps.executeQuery();
            rs.last();
            int i = rs.getRow();
            rs.beforeFirst();
            
            data = new Object [i] [2];
            i = 0;
            while (rs.next()){
                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("nama");
                i++;
            }

        }catch(SQLException e){
            System.out.println("Model Serach error"+e.getMessage());
        }
        
        String[] judulTabel ={"ID", "NAMA"};
        tabelModel = new DefaultTableModel (data,judulTabel);
        return tabelModel;
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                formKategori dialog = new formKategori();
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnADD;
    private javax.swing.JButton btnCANCEL;
    private javax.swing.JButton btnDELETE;
    private javax.swing.JButton btnUPDATE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JTable tblKATEGORI;
    private java.awt.TextField txtID;
    private java.awt.TextField txtNAMA;
    private java.awt.TextField txtSEARCH;
    // End of variables declaration//GEN-END:variables
}
