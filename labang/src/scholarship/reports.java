/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package scholarship;

import java.awt.print.PrinterException;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.text.MessageFormat;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author laira
 */
public class reports extends javax.swing.JFrame {

    /** Creates new form reports */
    public reports() {
        // Only admins with a valid session can open Reports
        if (!adminsession.isValidSession()) {
            JOptionPane.showMessageDialog(
                null,
                "Please login as an admin to view reports.",
                "Access Denied",
                JOptionPane.WARNING_MESSAGE
            );

            java.awt.EventQueue.invokeLater(() -> new login().setVisible(true));
            this.dispose();
            return;
        }

        initComponents();
        loadApplications();
  
        ButtonStyle.apply(jButton3);
        ButtonStyle.apply(btngenate);
        
 

    // --- 2. SUMMARY LABELS DESIGN ---
    // Make the labels look like "Cards" by setting font and color
    java.awt.Font labelFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16);
    
    labelTotal.setFont(labelFont);
    labelTotal.setForeground(new java.awt.Color(255, 255, 255)); // Neutral Gray
    
    labelApproved1.setFont(labelFont);
    labelApproved1.setForeground(new java.awt.Color(40, 167, 69)); // Success Green
    
    labelPending1.setFont(labelFont);
    labelPending1.setForeground(new java.awt.Color(255, 153, 0)); // Warning Orange
    
    labelRejected.setFont(labelFont);
    labelRejected.setForeground(new java.awt.Color(220, 53, 69)); // Danger Red

    // --- 3. TABLE DESIGN (Black Text) ---
    jTable1.setRowHeight(30);
    jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
    jTable1.setForeground(java.awt.Color.BLACK); // Word font is black
    jTable1.setGridColor(new java.awt.Color(230, 230, 230));
    jTable1.setBackground(java.awt.Color.WHITE);
    jTable1.setSelectionBackground(new java.awt.Color(0, 102, 204));
    jTable1.setSelectionForeground(java.awt.Color.WHITE);

    // Table Header Design
    jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    jTable1.getTableHeader().setBackground(new java.awt.Color(240, 240, 240));
    jTable1.getTableHeader().setForeground(java.awt.Color.BLACK); // Header text black
    jTable1.getTableHeader().setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200)));

    // Center table content
    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    for (int i = 0; i < jTable1.getColumnCount(); i++) {
        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }

    // --- 4. BUTTON DESIGN ---
    btngenate.setBackground(new java.awt.Color(0, 123, 255)); // Primary Blue
    btngenate.setForeground(java.awt.Color.WHITE); // White text for blue button
    btngenate.setFocusPainted(false);
    
    
    }

   private void loadApplications() {
          DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);

    int total = 0;
    int approved = 0;
    int pending = 0;
    int rejected = 0;

    String sql = "SELECT A_id, username, email, scholarship_name, status, grant_status FROM applications";

    try (Connection con = DBConnection.connectDB();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            String status = rs.getString("status");

            model.addRow(new Object[]{
                rs.getInt("A_id"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("scholarship_name"),
                status,
                rs.getString("grant_status")
            });

            total++;

            if (status != null) {
                switch (status.toLowerCase()) {
                    case "approved": approved++; break;
                    case "pending": pending++; break;
                    case "rejected": rejected++; break;
                }
            }
        }

        labelTotal.setText("Total: " + total);
        labelApproved1.setText("Approved: " + approved);
        labelPending1.setText("Pending: " + pending);
        labelRejected.setText("Rejected: " + rejected);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading applications: " + e.getMessage());
    }

    }
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        labelTotal = new javax.swing.JLabel();
        labelRejected = new javax.swing.JLabel();
        labelApproved1 = new javax.swing.JLabel();
        labelPending1 = new javax.swing.JLabel();
        btngenate = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setMinimumSize(new java.awt.Dimension(860, 520));
        jPanel1.setPreferredSize(new java.awt.Dimension(860, 520));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(0, 51, 102));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton3.setBackground(new java.awt.Color(153, 255, 255));
        jButton3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton3.setText("back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 90, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 0, 190, 460));

        jTable1.setBackground(new java.awt.Color(204, 204, 255));
        jTable1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "A_id", "username", "email", "scholarship_name", "status", "grant_status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 150, 620, 260));

        jLabel2.setFont(new java.awt.Font("Bell MT", 1, 24)); // NOI18N
        jLabel2.setText("Reports");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 150, 50));

        labelTotal.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        labelTotal.setText("Total:");
        jPanel1.add(labelTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 90, -1, -1));

        labelRejected.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        labelRejected.setText("Rejected:");
        jPanel1.add(labelRejected, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 90, -1, -1));

        labelApproved1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        labelApproved1.setText("Approved:");
        jPanel1.add(labelApproved1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 90, -1, -1));

        labelPending1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        labelPending1.setText("Pending:");
        jPanel1.add(labelPending1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 90, -1, -1));

        btngenate.setBackground(new java.awt.Color(153, 255, 255));
        btngenate.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        btngenate.setText("Generate");
        btngenate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngenateActionPerformed(evt);
            }
        });
        jPanel1.add(btngenate, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 10, 110, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 720, 460));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 883, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 458, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        AdminDashBoard lf = new AdminDashBoard(
            adminsession.getUsername(),
            adminsession.getEmail()
        );
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btngenateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngenateActionPerformed
        int appRow = jTable1.getSelectedRow();

        if (appRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student first.");
            return;
        }

        String studentName = jTable1.getValueAt(appRow, 1).toString();
        String scholarship = jTable1.getValueAt(appRow, 3).toString();
        String applicationStatus = jTable1.getValueAt(appRow, 4).toString();
        String grantStatus = jTable1.getValueAt(appRow, 5).toString();

        if (applicationStatus != null && applicationStatus.equalsIgnoreCase("Approved")
                && grantStatus != null && grantStatus.equalsIgnoreCase("Granted")) {

            CertificateForm cert = new CertificateForm(studentName, scholarship);
            cert.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Certificate can only be generated when the application is APPROVED and the grant status is GRANTED."
            );
        }

    }//GEN-LAST:event_btngenateActionPerformed

   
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
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                if (adminsession.isValidSession()) {
                    new reports().setVisible(true);
                } else {
                    new login().setVisible(true);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btngenate;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel labelApproved1;
    private javax.swing.JLabel labelPending1;
    private javax.swing.JLabel labelRejected;
    private javax.swing.JLabel labelTotal;
    // End of variables declaration//GEN-END:variables

}
