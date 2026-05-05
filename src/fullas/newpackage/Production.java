package fullas.newpackage;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

public class Production extends javax.swing.JFrame {

    MyConnection mydb = new MyConnection();
    PreparedStatement pst;
    ResultSet rs;
    DefaultTableModel tableStore;
    String oldProductNo;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Production.class.getName());

    public Production() {
        initComponents();
        
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        productDate.setText(formatter.format(date));

        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

                Date date = new Date();
                productDate.setText(format.format(date));

            }

        });
        timer.start();
        
        displayStore();
        setTitle("Manage Store");

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblStore = new javax.swing.JTable();
        txtProduct = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtUnitPrice = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtQuan = new javax.swing.JSpinner();
        btnAdd = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        btnDelete2 = new javax.swing.JButton();
        lblProductionUser = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        productDate = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(712, 740));
        setResizable(false);
        getContentPane().setLayout(null);

        tblStore.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblStore.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product No", "Name", "Unit Price", "Quantity", "Add Date"
            }
        ));
        tblStore.setAlignmentY(1.0F);
        tblStore.setEditingColumn(1);
        tblStore.setEditingRow(1);
        tblStore.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblStoreMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tblStoreMouseEntered(evt);
            }
        });
        jScrollPane1.setViewportView(tblStore);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 310, 670, 370);

        txtProduct.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtProduct.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 2, true));
        txtProduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtProductMouseClicked(evt);
            }
        });
        getContentPane().add(txtProduct);
        txtProduct.setBounds(20, 180, 120, 40);

        jLabel2.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Product No");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 140, 120, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Name");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(200, 140, 70, 30);

        txtName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtName.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 2, true));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNameMouseClicked(evt);
            }
        });
        getContentPane().add(txtName);
        txtName.setBounds(150, 180, 150, 40);

        jLabel4.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Unit Price");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(320, 140, 100, 30);

        txtUnitPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUnitPrice.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 2, true));
        txtUnitPrice.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtUnitPriceMouseClicked(evt);
            }
        });
        txtUnitPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtUnitPriceKeyTyped(evt);
            }
        });
        getContentPane().add(txtUnitPrice);
        txtUnitPrice.setBounds(310, 180, 120, 40);

        jLabel5.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Quantity");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(440, 140, 90, 30);

        txtQuan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtQuan.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 2, true));
        txtQuan.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                txtQuanStateChanged(evt);
            }
        });
        txtQuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtQuanKeyTyped(evt);
            }
        });
        getContentPane().add(txtQuan);
        txtQuan.setBounds(440, 180, 90, 40);

        btnAdd.setBackground(new java.awt.Color(204, 204, 255));
        btnAdd.setText("Add");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdd);
        btnAdd.setBounds(20, 240, 110, 40);

        btnDelete.setBackground(new java.awt.Color(255, 204, 204));
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btnDelete);
        btnDelete.setBounds(280, 240, 110, 40);

        btnUpdate.setBackground(new java.awt.Color(255, 255, 204));
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        getContentPane().add(btnUpdate);
        btnUpdate.setBounds(150, 240, 110, 40);

        btnExit.setBackground(new java.awt.Color(255, 153, 153));
        btnExit.setFont(new java.awt.Font("Liberation Sans", 1, 25)); // NOI18N
        btnExit.setText("Exit");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });
        getContentPane().add(btnExit);
        btnExit.setBounds(560, 210, 130, 70);

        btnDelete2.setBackground(new java.awt.Color(204, 255, 204));
        btnDelete2.setText("Go Back");
        btnDelete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDelete2ActionPerformed(evt);
            }
        });
        getContentPane().add(btnDelete2);
        btnDelete2.setBounds(410, 240, 130, 40);

        lblProductionUser.setBackground(new java.awt.Color(255, 255, 255));
        lblProductionUser.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        lblProductionUser.setForeground(new java.awt.Color(255, 204, 255));
        lblProductionUser.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "User", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("League Spartan SemiBold", 1, 15), new java.awt.Color(255, 255, 255))); // NOI18N
        getContentPane().add(lblProductionUser);
        lblProductionUser.setBounds(550, 140, 140, 50);

        jLabel67.setFont(new java.awt.Font("Tahoma", 1, 55)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(204, 255, 255));
        jLabel67.setText("Stock Management");
        getContentPane().add(jLabel67);
        jLabel67.setBounds(80, 10, 550, 80);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/wallpaper/integrated-circuit-board-wallpaper-technology-digital-motherboard-background-free-vector.jpg"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(-4, 0, 720, 740);

        productDate.setText("jLabel6");
        getContentPane().add(productDate);
        productDate.setBounds(440, 100, 46, 18);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void tblStoreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblStoreMouseClicked
        tableStore = (DefaultTableModel) tblStore.getModel();
        int x = tblStore.getSelectedRow();
        txtProduct.setText(tableStore.getValueAt(x, 0).toString());
        txtName.setText(tableStore.getValueAt(x, 1).toString());
        float price = Float.parseFloat(tableStore.getValueAt(x, 2).toString());
        txtUnitPrice.setText(String.valueOf(price));
        int qty = Integer.parseInt(tableStore.getValueAt(x, 3).toString());
        txtQuan.setValue(qty);
        oldProductNo = txtProduct.getText();
    }//GEN-LAST:event_tblStoreMouseClicked

    private void tblStoreMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblStoreMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_tblStoreMouseEntered

    private void txtProductMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProductMouseClicked

    }//GEN-LAST:event_txtProductMouseClicked

    private void txtNameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseClicked

    }//GEN-LAST:event_txtNameMouseClicked

    private void txtUnitPriceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUnitPriceMouseClicked

    }//GEN-LAST:event_txtUnitPriceMouseClicked

    private void txtQuanStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_txtQuanStateChanged
        if (Integer.valueOf(txtQuan.getValue().toString()) < 0) {
            JOptionPane.showMessageDialog(null, "Invalid Quantity!");
            txtQuan.setValue(0);
        }

    }//GEN-LAST:event_txtQuanStateChanged

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed

        if (valied() && insert()) {

            try {
                tableStore = (DefaultTableModel) tblStore.getModel();
                String msg = "INSERT INTO store(ProductNo,Name,UnitPrice,Quantity,Date) VALUES(?,?,?,?,?)";
                pst = mydb.con.prepareStatement(msg);
                pst.setString(1, txtProduct.getText());
                pst.setString(2, txtName.getText());
                pst.setString(3, txtUnitPrice.getText());
                pst.setObject(4, txtQuan.getValue());
                
                
                
                pst.setString(5, productDate.getText());
                
                pst.executeUpdate();

                String product = txtProduct.getText();
                String name = txtName.getText();
                String price = txtUnitPrice.getText();
                Object quan = txtQuan.getValue();
                Object date = productDate.getText();
                Object[] data = {product, name, price, quan,date};
                tableStore.addRow(data);
                clear();
                displayStore();
            } catch (SQLException ex) {
                System.getLogger(Production.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        try {
            if (!txtProduct.getText().trim().equals("")) {
                String msg = "DELETE FROM store WHERE ProductNo=?";
                pst = mydb.con.prepareStatement(msg);
                pst.setString(1, txtProduct.getText());
                pst.executeUpdate();
                displayStore();
                clear();
                JOptionPane.showMessageDialog(null, "Product Deleted");

            } else {
                JOptionPane.showMessageDialog(null, "Can't Delete this product");

            }

        } catch (SQLException ex) {
            System.getLogger(Production.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

        if (valied()) {
            try {
                String msg = "UPDATE store set  Name=?, UnitPrice=? , Quantity=? WHERE ProductNo=?";
                pst = mydb.con.prepareCall(msg);
                pst.setString(1, txtName.getText());
                pst.setString(2, txtUnitPrice.getText());
                pst.setString(3, txtQuan.getValue().toString());
                pst.setString(4, oldProductNo);
                pst.executeUpdate();
                displayStore();
                JOptionPane.showMessageDialog(null, "Product Update");

            } catch (SQLException ex) {
                System.getLogger(Production.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnExitActionPerformed

    private void btnDelete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete2ActionPerformed
        Sale obj2 = new Sale();
        obj2.setVisible(true);
        obj2.lblUser.setText(lblProductionUser.getText());
        dispose();
    }//GEN-LAST:event_btnDelete2ActionPerformed

    private void txtUnitPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUnitPriceKeyTyped
        char c = evt.getKeyChar();

        // Allow digits, backspace, delete
        if (Character.isDigit(c) || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE) {
            return;
        }

        // Allow one decimal point (.)
        if (c == '.' && !txtUnitPrice.getText().contains(".")) {
            return;
        }

        // Otherwise block input
        evt.consume();
    }//GEN-LAST:event_txtUnitPriceKeyTyped

    private void txtQuanKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtQuanKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
            evt.consume(); // prevent typing non-numeric
        }
    }//GEN-LAST:event_txtQuanKeyTyped

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Production().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDelete2;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JLabel lblProductionUser;
    private javax.swing.JLabel productDate;
    private javax.swing.JTable tblStore;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtProduct;
    private javax.swing.JSpinner txtQuan;
    private javax.swing.JTextField txtUnitPrice;
    // End of variables declaration//GEN-END:variables

    private boolean valied() {
        if (txtProduct.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter Product");
            return false;
        }
        if (txtName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter Product Name");
            return false;
        }
        if (txtUnitPrice.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter Price");
            return false;
        }
        if (txtQuan.getValue() == null) {
            JOptionPane.showMessageDialog(null, "Enter Quantity");
            return false;
        }
        return true;
    }

    private void clear() {
        txtQuan.setValue(0);
        txtProduct.setText("");
        txtName.setText("");
        txtUnitPrice.setText("");
    }

    private void displayStore() {
        try {
            tableStore = (DefaultTableModel) tblStore.getModel();
            while (tableStore.getRowCount() != 0) {
                tableStore.removeRow(0);
            }
            String msg = "SELECT * FROM store";
            pst = mydb.con.prepareStatement(msg);
            rs = pst.executeQuery();
            while (rs.next()) {
                String prc = rs.getString(1);
                String nam = rs.getString(2);
                float unp = rs.getFloat(3);
                int quan = rs.getInt(4);
                String date = rs.getString(5);
                Object rowdata[] = {prc, nam, unp, quan,date};
                tableStore.addRow(rowdata);
            }
        } catch (SQLException ex) {
            System.getLogger(Production.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private boolean insert() {
        try {
            String msg = "SELECT ProductNo from store";
            pst = mydb.con.prepareStatement(msg);
            rs = pst.executeQuery();
            while (rs.next()) {
                if (txtProduct.getText().equals(rs.getString(1))) {
                    JOptionPane.showMessageDialog(null, "Product is already have");
                    txtProduct.requestFocus();
                    return false;
                }
            }
        } catch (SQLException ex) {
            System.getLogger(Production.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return true;
    }

}
