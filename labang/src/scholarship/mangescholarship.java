/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package scholarship;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author laira
 */
public class mangescholarship extends javax.swing.JFrame {

    public mangescholarship() {
          if (!adminsession.isValidSession()) {
            JOptionPane.showMessageDialog(null, "Please login to access the mangescholarship .", "Access Denied", JOptionPane.WARNING_MESSAGE);
            
            // Redirect to login screen
            java.awt.EventQueue.invokeLater(() -> {
                new login().setVisible(true);
            });} 
        initComponents();
        setTitle("UniFAST Scholarship Offers Management");
        displayScholarships();
     
        
        ButtonStyle.apply(jButton3);
        ButtonStyle.apply(delete2);
        ButtonStyle.apply(ADD1);
        ButtonStyle.apply(update1);
        ButtonStyle.apply(Refresh);
            ButtonStyle.apply(delete);
            
            jTable1.setRowHeight(30);
    jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
    jTable1.setForeground(java.awt.Color.BLACK); // Words are black
    jTable1.setSelectionBackground(new java.awt.Color(0, 153, 204));
    jTable1.setSelectionForeground(java.awt.Color.WHITE);
    jTable1.setShowVerticalLines(false);
    jTable1.setGridColor(new java.awt.Color(235, 235, 235));

    // Table Header Styling
    jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    jTable1.getTableHeader().setBackground(new java.awt.Color(245, 245, 245));
    jTable1.getTableHeader().setForeground(java.awt.Color.BLACK); // Header text black
    jTable1.getTableHeader().setReorderingAllowed(false);

    // Center Table Text
    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    for (int i = 0; i < jTable1.getColumnCount(); i++) {
        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }

    // --- 3. BUTTON & SEARCH FIELD DESIGN ---
    jTextField1.setBorder(javax.swing.BorderFactory.createCompoundBorder(
        javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200)),
        javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5)));
    
 
    }
     private void displayScholarships() {
    // 1. Updated SQL to select the specific fields you requested
    // Note: I'm assuming your table name is 'scholarships'. Change if it's 'labang'
  String sql = "SELECT Offer_id, uniFAST_Offer, amount, slots, Description,Requirements FROM scholarships";

        try (Connection con = DBConnection.connectDB();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("Offer_id"),
                    rs.getString("uniFAST_Offer"),
                    rs.getDouble("amount"),
                    rs.getString("slots"),
                    rs.getString("Description"),
                     rs.getString("Requirements")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading scholarships: " + e.getMessage());
        }

     }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        delete = new javax.swing.JToggleButton();
        jTextField1 = new javax.swing.JTextField();
        ADD1 = new javax.swing.JToggleButton();
        update1 = new javax.swing.JToggleButton();
        Refresh = new javax.swing.JToggleButton();
        delete2 = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(860, 520));

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(0, 51, 102));
        jPanel3.setMinimumSize(new java.awt.Dimension(860, 520));
        jPanel3.setPreferredSize(new java.awt.Dimension(860, 520));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton3.setBackground(new java.awt.Color(153, 255, 255));
        jButton3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton3.setText("back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 100, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 180, 540));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Offer_id", "uniFAST_Offer", "amount", "slots", "Description", "Requirements"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 110, 610, 280));

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jPanel2.setMinimumSize(new java.awt.Dimension(880, 520));
        jPanel2.setPreferredSize(new java.awt.Dimension(880, 520));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 501, -1));

        delete.setBackground(new java.awt.Color(153, 255, 255));
        delete.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        delete.setText("SEARCH");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        jPanel2.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 30, -1, 30));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, 100, 30));

        ADD1.setBackground(new java.awt.Color(153, 255, 255));
        ADD1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        ADD1.setText("Add");
        ADD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD1ActionPerformed(evt);
            }
        });
        jPanel2.add(ADD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 100, 30));

        update1.setBackground(new java.awt.Color(153, 255, 255));
        update1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        update1.setText("Update");
        update1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update1ActionPerformed(evt);
            }
        });
        jPanel2.add(update1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 110, 30));

        Refresh.setBackground(new java.awt.Color(153, 255, 255));
        Refresh.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        Refresh.setText("Refresh");
        Refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RefreshActionPerformed(evt);
            }
        });
        jPanel2.add(Refresh, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 30, 110, 30));

        delete2.setBackground(new java.awt.Color(153, 255, 255));
        delete2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        delete2.setText("Delete");
        delete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete2ActionPerformed(evt);
            }
        });
        jPanel2.add(delete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 30, 110, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 10, 680, 80));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 710, 540));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 877, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        String search = jTextField1.getText().trim();
        if (search.isEmpty()) {
            displayScholarships();
            return;
        }
        String sql = "SELECT Offer_id, uniFAST_Offer, amount, slots, Description, Requirements " +
                     "FROM scholarships WHERE uniFAST_Offer LIKE ? OR Description LIKE ? OR Requirements LIKE ?";

        try (Connection con = DBConnection.connectDB();
             PreparedStatement pst = con.prepareStatement(sql)) {

            String like = "%" + search + "%";
            pst.setString(1, like);
            pst.setString(2, like);
            pst.setString(3, like);

            ResultSet rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("Offer_id"),
                    rs.getString("uniFAST_Offer"),
                    rs.getDouble("amount"),
                    rs.getString("slots"),
                    rs.getString("Description"),
                    rs.getString("Requirements")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Search failed: " + e.getMessage());
        }
    }//GEN-LAST:event_deleteActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
 
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
  addscholarship lf = new addscholarship();
        lf.setVisible(true);
        this.dispose();      
    }//GEN-LAST:event_ADD1ActionPerformed

    private void update1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update1ActionPerformed
     int row = jTable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a scholarship first!");
            return;
        }

        int id = (Integer) jTable1.getValueAt(row, 0);
        String name = jTable1.getValueAt(row, 1).toString();
        double amount = Double.parseDouble(jTable1.getValueAt(row, 2).toString());
        String slots = jTable1.getValueAt(row, 3).toString();
        String desc = jTable1.getValueAt(row, 4).toString();
        String req = jTable1.getValueAt(row, 5).toString();

        new addscholarship(id, name, amount, slots, desc, req).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_update1ActionPerformed

    private void RefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RefreshActionPerformed
        displayScholarships();      
    }//GEN-LAST:event_RefreshActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
      int row = jTable1.getSelectedRow();
        jTextField1.setText(jTable1.getValueAt(row, 1).toString());
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        AdminDashBoard lf = new AdminDashBoard(
            adminsession.getUsername(),
            adminsession.getEmail()
        );
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void delete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete2ActionPerformed
                                      

    int row = jTable1.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a scholarship to delete!");
        return;
    }

    int id = Integer.parseInt(jTable1.getValueAt(row, 0).toString());

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this scholarship?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        String sql = "DELETE FROM scholarships WHERE Offer_id = ?";

        try (Connection con = DBConnection.connectDB();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int deleted = pst.executeUpdate();

            if (deleted > 0) {
                JOptionPane.showMessageDialog(this, "Scholarship deleted successfully!");
                displayScholarships(); // refresh table
            } else {
                JOptionPane.showMessageDialog(this, "Delete failed!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting: " + e.getMessage());
        }
    }

    }//GEN-LAST:event_delete2ActionPerformed

    /**
     * @param args the command line arguments
     */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(mangescholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(mangescholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(mangescholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(mangescholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new mangescholarship().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton ADD1;
    private javax.swing.JToggleButton Refresh;
    private javax.swing.JToggleButton delete;
    private javax.swing.JToggleButton delete2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JToggleButton update1;
    // End of variables declaration//GEN-END:variables

}
