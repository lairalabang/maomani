
package scholarship;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import scholarship.userdashboard;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import scholarship.DBConnection;
import scholarship.homepage;
import scholarship.login;

/**
 *
 * @author laira
 */
public class AdminDashBoard extends javax.swing.JFrame {


   public static AdminDashBoard instance; // static reference
    
   
    
     Connection con;
   
  
    public AdminDashBoard(String username, String email) {
    if (!adminsession.isValidSession()) {
            JOptionPane.showMessageDialog(null, "Please login to access the Admin Dashboard.", "Access Denied", JOptionPane.WARNING_MESSAGE);
            
            // Redirect to login screen
            java.awt.EventQueue.invokeLater(() -> {
                new login().setVisible(true);
            });
            
         
            this.dispose();
            return; 
        }
        
        
        
        initComponents();
      if (adminsession.isValidSession()) {
        
        jLabel2.setText("Welcome: " + adminsession.getUsername());
        lblName.setText("Welcome: " + adminsession.getUsername());
        lblEmail.setText("Email: " + adminsession.getEmail());
         lblRole.setText("Role: " + adminsession.getRole());
              instance = this;
    
       
       }

       ButtonStyle.apply(jButton1);
       ButtonStyle.apply(jButton2);
       ButtonStyle.apply(staff);
       ButtonStyle.apply(staff2);
       ButtonStyle.apply(staff3);
       ButtonStyle.apply(staff4);
       
        // Load stats from the database
        loadDashboardStats();
    
    }

     private void loadDashboardStats() {
      
           // Use try-with-resources for automatic resource management
    try (Connection con = DBConnection.getConnection()) {

        // Total Students
        try (PreparedStatement psStudent = con.prepareStatement(
                "SELECT COUNT(*) FROM labang WHERE LOWER(TRIM(role)) = 'student'");
             ResultSet rsStudent = psStudent.executeQuery()) {
            if (rsStudent.next()) {
                jLabel1.setText("Total student: " + rsStudent.getInt(1));
            }
        }

        // Total Applications
        try (PreparedStatement psApplications = con.prepareStatement(
                "SELECT COUNT(*) FROM applications");
             ResultSet rsApplications = psApplications.executeQuery()) {
            if (rsApplications.next()) {
                jLabel3.setText("Applications: " + rsApplications.getInt(1));
            }
        }

        // Approved Applications (case-insensitive & trimmed)
        try (PreparedStatement psApproved = con.prepareStatement(
                "SELECT COUNT(*) FROM applications WHERE LOWER(TRIM(status)) = 'approved'");
             ResultSet rsApproved = psApproved.executeQuery()) {
            if (rsApproved.next()) {
                jLabel4.setText("Approved: " + rsApproved.getInt(1));
            }
        }

        // Total Scholarships
        try (PreparedStatement psScholarship = con.prepareStatement(
                "SELECT COUNT(*) FROM scholarships");
             ResultSet rsScholarship = psScholarship.executeQuery()) {
            if (rsScholarship.next()) {
                jLabel5.setText("Scholarships: " + rsScholarship.getInt(1));
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading dashboard stats: " + e.getMessage());
    }
     
     }
 

   

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        reports = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        staff = new javax.swing.JButton();
        staff2 = new javax.swing.JButton();
        staff3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        staff4 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        lblEmail = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setFocusTraversalPolicyProvider(true);
        setMinimumSize(new java.awt.Dimension(860, 520));
        setPreferredSize(new java.awt.Dimension(860, 520));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        reports.setBackground(new java.awt.Color(0, 51, 102));
        reports.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(153, 255, 255));
        jButton1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton1.setText("logout");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        reports.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 150, 40));

        staff.setBackground(new java.awt.Color(153, 255, 255));
        staff.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        staff.setText("Profile");
        staff.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                staffStateChanged(evt);
            }
        });
        staff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staffActionPerformed(evt);
            }
        });
        reports.add(staff, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 150, 30));

        staff2.setBackground(new java.awt.Color(153, 255, 255));
        staff2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        staff2.setText("Student");
        staff2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staff2ActionPerformed(evt);
            }
        });
        reports.add(staff2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 150, 30));

        staff3.setBackground(new java.awt.Color(153, 255, 255));
        staff3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        staff3.setText("Application");
        staff3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staff3ActionPerformed(evt);
            }
        });
        reports.add(staff3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 150, 30));

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("WELCOME");
        reports.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 120, 35));

        staff4.setBackground(new java.awt.Color(153, 255, 255));
        staff4.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        staff4.setText("unifast");
        staff4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staff4ActionPerformed(evt);
            }
        });
        reports.add(staff4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 150, 30));

        jButton2.setBackground(new java.awt.Color(153, 255, 255));
        jButton2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton2.setText("Reports");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        reports.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 150, 30));

        jPanel1.add(reports, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 490));

        jPanel6.setBackground(new java.awt.Color(204, 204, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEmail.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblEmail.setText("email:");
        jPanel6.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 288, 40));

        lblName.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblName.setText("Name:");
        jPanel6.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 288, 25));

        lblRole.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblRole.setText("Role:");
        lblRole.setPreferredSize(new java.awt.Dimension(467, 381));
        jPanel6.add(lblRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 97, 288, 26));

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 600, 140));

        jPanel2.setBackground(new java.awt.Color(153, 153, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 143, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel1.setText("Total student:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 190, 150, 110));

        jLabel3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel3.setText("Applications:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(53, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 190, 160, 110));

        jLabel4.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel4.setText("Approved:");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addContainerGap(64, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 190, 150, 110));

        jLabel5.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel5.setText("scholarships:");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 130, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 630, 490));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 490));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        reports lf = new reports ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void staff4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staff4ActionPerformed
        mangescholarship lf = new mangescholarship ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_staff4ActionPerformed

    private void staff3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staff3ActionPerformed
        manageapplication lf = new manageapplication ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_staff3ActionPerformed

    private void staff2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staff2ActionPerformed
        managestudent  lf = new  managestudent  ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_staff2ActionPerformed

    private void staffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staffActionPerformed
        editprofileadmin lf = new   editprofileadmin ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_staffActionPerformed

    private void staffStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_staffStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_staffStateChanged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        adminsession.clear(); // ✅ clear session properly
        JOptionPane.showMessageDialog(this, "Logged out successfully!");

        new login().setVisible(true); // go back to login
        this.dispose();               // clo
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(AdminDashBoard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminDashBoard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminDashBoard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminDashBoard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                if (adminsession.isValidSession()) {
                    new AdminDashBoard(adminsession.getUsername(), adminsession.getEmail()).setVisible(true);
                } else {
                    new login().setVisible(true);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblRole;
    private javax.swing.JPanel reports;
    private javax.swing.JButton staff;
    private javax.swing.JButton staff2;
    private javax.swing.JButton staff3;
    private javax.swing.JButton staff4;
    // End of variables declaration//GEN-END:variables

}
