/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scholarship;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author laira
 */
public class addscholarship extends javax.swing.JFrame {

     private String mode = "ADD";
    private int offerId = 0;
    
    public addscholarship() {
        initComponents();
             mode = "ADD";
        
    }

  public addscholarship(int id, String name, double amount, String slots, String description, String requirements) {
        initComponents();

        mode = "EDIT";
        offerId = id;

        en1.setText(name);
        en.setText(String.valueOf(amount));
        el.setText(slots);
        jTextField4.setText(description);
        jTextField3.setText(requirements);

        save.setText("UPDATE");
  }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        role = new javax.swing.JPanel();
        email = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        username = new javax.swing.JLabel();
        en = new javax.swing.JTextField();
        rl = new javax.swing.JLabel();
        el = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        save = new javax.swing.JButton();
        en1 = new javax.swing.JTextField();
        username1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(860, 520));
        setPreferredSize(new java.awt.Dimension(860, 520));

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setMinimumSize(new java.awt.Dimension(860, 520));
        jPanel1.setPreferredSize(new java.awt.Dimension(860, 520));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(0, 51, 102));
        jPanel3.setMinimumSize(new java.awt.Dimension(880, 520));
        jPanel3.setPreferredSize(new java.awt.Dimension(880, 520));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton3.setBackground(new java.awt.Color(153, 255, 255));
        jButton3.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton3.setText("Back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 170, 550));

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

        role.setBackground(new java.awt.Color(204, 204, 255));
        role.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        email.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        email.setText("Slots:");
        role.add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 53, 25));

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel3.setText("Requirements:");
        role.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, -1, 25));

        username.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        username.setText("Amount:");
        role.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, -1, 25));

        en.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enActionPerformed(evt);
            }
        });
        role.add(en, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 314, -1));

        rl.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        rl.setText(" Description:");
        role.add(rl, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 110, 25));

        el.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                elActionPerformed(evt);
            }
        });
        role.add(el, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 314, -1));

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });
        role.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 314, -1));

        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });
        role.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 230, 314, -1));

        jButton2.setBackground(new java.awt.Color(153, 255, 255));
        jButton2.setText("EDIT");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        role.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 40, 132, -1));

        save.setBackground(new java.awt.Color(153, 255, 255));
        save.setText("SAVE");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });
        role.add(save, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 132, -1));

        en1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                en1ActionPerformed(evt);
            }
        });
        role.add(en1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 290, -1));

        username1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        username1.setText("UniFAST Offer name:");
        role.add(username1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, -1, 25));

        jPanel1.add(role, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, 550, 400));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 730, 550));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 900, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 900, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
      mangescholarship lf = new mangescholarship();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void enActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enActionPerformed

    private void elActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_elActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_elActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     mode = "EDIT";
        JOptionPane.showMessageDialog(this, "Edit mode enabled. Click SAVE to update.");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
    
        String name = en1.getText().trim();
        String amountStr = en.getText().trim();
        String slots = el.getText().trim();
        String desc = jTextField4.getText().trim();
        String req = jTextField3.getText().trim();

        if (name.isEmpty() || amountStr.isEmpty() || slots.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete all fields!");
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);

            Connection con = DBConnection.connectDB();
            PreparedStatement pst;

            if (mode.equals("ADD")) {

                String sql = "INSERT INTO scholarships (uniFAST_Offer, amount, slots, Description, Requirements) VALUES (?, ?, ?, ?, ?)";
                pst = con.prepareStatement(sql);

                pst.setString(1, name);
                pst.setDouble(2, amount);
                pst.setString(3, slots);
                pst.setString(4, desc);
                pst.setString(5, req);

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Added!");

            } else {

                String sql = "UPDATE scholarships SET uniFAST_Offer=?, amount=?, slots=?, Description=?, Requirements=? WHERE Offer_id=?";
                pst = con.prepareStatement(sql);

                pst.setString(1, name);
                pst.setDouble(2, amount);
                pst.setString(3, slots);
                pst.setString(4, desc);
                pst.setString(5, req);
                pst.setInt(6, offerId);

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Updated!");
            }

            new mangescholarship().setVisible(true);
            this.dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Amount must be number!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

    }//GEN-LAST:event_saveActionPerformed

    private void en1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_en1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_en1ActionPerformed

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
            java.util.logging.Logger.getLogger(addscholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addscholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addscholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addscholarship.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new addscholarship().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField el;
    private javax.swing.JLabel email;
    private javax.swing.JTextField en;
    private javax.swing.JTextField en1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JLabel rl;
    private javax.swing.JPanel role;
    private javax.swing.JButton save;
    private javax.swing.JLabel username;
    private javax.swing.JLabel username1;
    // End of variables declaration//GEN-END:variables
}
