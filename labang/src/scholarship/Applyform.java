/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scholarship;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author laira
 */
public class Applyform extends javax.swing.JFrame {
   private int offer_id;        // Stores the scholarship ID
    private String scholarshipName;   

    public Applyform() {
           if (!UserSession.isValidSession()) {
            JOptionPane.showMessageDialog(null, "Please login to access the .Applyform", "Access Denied", JOptionPane.WARNING_MESSAGE);
            
            // Redirect to login screen
            java.awt.EventQueue.invokeLater(() -> {
                new login().setVisible(true);
            });
            
            // Close this window before it even finishes loading
            this.dispose();
            return; 
        }
        initComponents();
     
        
        // Prefill using logged-in user info instead of adminsession
        String currentUserEmail = UserSession.getEmail();
        if (currentUserEmail != null && !currentUserEmail.isEmpty()) {
            txtEmail.setText(currentUserEmail);
            txtEmail.setEditable(false);
        }
        ButtonStyle.apply(jButton1);
        ButtonStyle.apply(jButton2);
        ButtonStyle.apply(jButton4);
        ButtonStyle.apply(jButton5);
    }
  public void setScholarshipData(int id, String name, String email, String requirements) {
    this.offer_id = id;
    this.scholarshipName = name;

    txtScholarshipID.setText(String.valueOf(id));
    txtScholarship.setText(name);
    txtEmail.setText(email);
    txtReqDisplay.setText(requirements != null ? requirements : "");
    txtReqDisplay.setText("");
    chkRequirementsAck.setSelected(false);

    txtScholarshipID.setEditable(false);
    txtScholarship.setEditable(false);
    txtEmail.setEditable(false);
  }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtScholarshipID = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txtRequirements = new javax.swing.JLabel();
        txtReqDisplay = new javax.swing.JTextField();
        txtScholarship = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        chkRequirementsAck = new javax.swing.JCheckBox();
        jTextField1 = new javax.swing.JTextField();
        txtRequirements1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(860, 560));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 450, -1));

        jLabel2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel2.setText("Offer_id:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 120, -1, -1));

        jLabel3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel3.setText("Email:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 170, -1, -1));

        jLabel4.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jLabel4.setText("uniFAST_Offer:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 240, -1, -1));

        txtScholarshipID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtScholarshipIDActionPerformed(evt);
            }
        });
        jPanel1.add(txtScholarshipID, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 300, 30));

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        jPanel1.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 170, 290, 30));

        jButton1.setBackground(new java.awt.Color(153, 255, 255));
        jButton1.setFont(new java.awt.Font("Bell MT", 1, 18)); // NOI18N
        jButton1.setText("submit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 410, 110, 43));

        jPanel5.setBackground(new java.awt.Color(0, 51, 102));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setBackground(new java.awt.Color(153, 255, 255));
        jButton2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton2.setText("Logout");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 150, 30));

        jButton4.setBackground(new java.awt.Color(153, 255, 255));
        jButton4.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton4.setText("HOME");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 150, 50));

        jButton5.setBackground(new java.awt.Color(153, 255, 255));
        jButton5.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton5.setText("Back");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 80, 30));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 500));
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(211, 475, 131, -1));

        txtRequirements.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        txtRequirements.setText("Description:");
        jPanel1.add(txtRequirements, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 380, 110, -1));

        txtReqDisplay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReqDisplayActionPerformed(evt);
            }
        });
        jPanel1.add(txtReqDisplay, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 290, 40));

        txtScholarship.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtScholarshipActionPerformed(evt);
            }
        });
        jPanel1.add(txtScholarship, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 230, 290, 40));

        jLabel1.setFont(new java.awt.Font("Bell MT", 0, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Applyform");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 344, 56));

        chkRequirementsAck.setText("jCheckBox1");
        jPanel1.add(chkRequirementsAck, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 340, 20, -1));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, 280, 30));

        txtRequirements1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        txtRequirements1.setText("Requirements:");
        jPanel1.add(txtRequirements1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 300, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, -20, 650, 520));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 840, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtScholarshipIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtScholarshipIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtScholarshipIDActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
String username = UserSession.getUsername();
String email = txtEmail.getText();
String scholarshipName = txtScholarship.getText();
String notes = txtReqDisplay.getText();

if (scholarshipName.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please enter scholarship name!");
    return;
}

if (notes.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please enter your description or notes!");
    return;
}

try {

        Connection con = DBConnection.connectDB();

    // Block if this email already has any application
    String checkSql = "SELECT 1 FROM applications WHERE email=? LIMIT 1";
    try (PreparedStatement checkPst = con.prepareStatement(checkSql)) {
        checkPst.setString(1, email);
        ResultSet rs = checkPst.executeQuery();
        if (rs.next()) {
            JOptionPane.showMessageDialog(this, "You already submitted an application and cannot apply again.");
            return;
        }
    }

    String sql = "INSERT INTO applications(username,email,scholarship_name,details,status) VALUES(?,?,?,?,?)";
    PreparedStatement pst = con.prepareStatement(sql);

    pst.setString(1, username);
    pst.setString(2, email);
    pst.setString(3, scholarshipName);
    pst.setString(4, notes);
    pst.setString(5, "Pending");

    pst.executeUpdate();

    JOptionPane.showMessageDialog(this,"Application Submitted Successfully!");

    txtReqDisplay.setText("");
    txtScholarship.setText("");

    new viewapplication().setVisible(true);
    this.dispose();

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,"Error: "+e.getMessage());
}


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        UserSession.clear();
        new homepage().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       userdashboard lf = new   userdashboard ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
      userdashboard lf = new   userdashboard ();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void txtReqDisplayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReqDisplayActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtReqDisplayActionPerformed

    private void txtScholarshipActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtScholarshipActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtScholarshipActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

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
            java.util.logging.Logger.getLogger(Applyform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Applyform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Applyform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Applyform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Applyform().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox chkRequirementsAck;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtReqDisplay;
    private javax.swing.JLabel txtRequirements;
    private javax.swing.JLabel txtRequirements1;
    private javax.swing.JTextField txtScholarship;
    private javax.swing.JTextField txtScholarshipID;
    // End of variables declaration//GEN-END:variables



  
}
