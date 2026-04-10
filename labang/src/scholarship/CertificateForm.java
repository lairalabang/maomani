
package scholarship;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.time.LocalDate;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author laira
 */
public class CertificateForm extends javax.swing.JFrame {

    private String scholarshipName = "Scholarship";

    /**
     * Creates new form CertificateForm
     */
    public CertificateForm() {
        initComponents();
        populateCertificate();
        ButtonStyle.apply(btnPrint);
        ButtonStyle.apply(btnClose);
    }

    public CertificateForm(String scholarshipName) {
        initComponents();
        if (scholarshipName != null && !scholarshipName.trim().isEmpty()) {
            this.scholarshipName = scholarshipName.trim();
        }
        populateCertificate();
        ButtonStyle.apply(btnPrint);
        ButtonStyle.apply(btnClose);
      
       
    }

    public CertificateForm(String recipientName, String scholarshipName) {
        initComponents();
        if (scholarshipName != null && !scholarshipName.trim().isEmpty()) {
            this.scholarshipName = scholarshipName.trim();
        }
        populateCertificateWith(recipientName);
        ButtonStyle.apply(btnPrint);
        ButtonStyle.apply(btnClose);
    }

    private void populateCertificate() {
        String name = UserSession.getUsername();
        if (name == null || name.trim().isEmpty()) {
            name = "Student";
        }

        lblRecipientName.setText(name);
        lblScholarshipName.setText(this.scholarshipName);
        lblDate.setText(LocalDate.now().toString());
    }

    private void populateCertificateWith(String recipientName) {
        String name = recipientName;
        if (name == null || name.trim().isEmpty()) {
            name = "Student";
        }
        lblRecipientName.setText(name);
        lblScholarshipName.setText(this.scholarshipName);
        lblDate.setText(LocalDate.now().toString());
    }
    private void saveCertificate() {

        try {

            BufferedImage image = new BufferedImage(
                    certificatePanel.getWidth(),
                    certificatePanel.getHeight(),
                    BufferedImage.TYPE_INT_RGB);

            Graphics2D g2d = image.createGraphics();

            jPanel1.printAll(g2d);

            g2d.dispose();

            String filename = "Certificate_" + lblRecipientName.getText().replace(" ", "_") + ".png";

            File folder = new File("certificates");

            if (!folder.exists()) {
                folder.mkdir();
            }

            File file = new File(folder, filename);

            ImageIO.write(image, "png", file);

            JOptionPane.showMessageDialog(this,
                    "Certificate saved successfully!\nLocation:image  " + file.getAbsolutePath());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error saving certificate: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblOrg = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblPresentedTo = new javax.swing.JLabel();
        lblRecipientName = new javax.swing.JLabel();
        lblBody = new javax.swing.JLabel();
        lblScholarshipName = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        certificatePanel = new javax.swing.JLabel();
        btnPrint = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblOrg.setFont(new java.awt.Font("Bell MT", 0, 24)); // NOI18N
        lblOrg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblOrg.setText("UNIFAST Scholarship System");
        jPanel1.add(lblOrg, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 50, 330, 60));

        lblTitle.setFont(new java.awt.Font("Bell MT", 1, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("CERTIFICATE");
        jPanel1.add(lblTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 250, 60));

        lblPresentedTo.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lblPresentedTo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPresentedTo.setText("This certificate is proudly presented to");
        jPanel1.add(lblPresentedTo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, 260, 80));

        lblRecipientName.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        lblRecipientName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRecipientName.setText("Student name:");
        jPanel1.add(lblRecipientName, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 180, 140, 40));

        lblBody.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        lblBody.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBody.setText("for successfully completing the scholarship application");
        jPanel1.add(lblBody, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 430, 50));

        lblScholarshipName.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        lblScholarshipName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblScholarshipName.setText("scholarship name");
        jPanel1.add(lblScholarshipName, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 200, 40));

        lblDate.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        lblDate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDate.setText("Date:");
        jPanel1.add(lblDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 280, 160, 50));

        certificatePanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fram.jpg"))); // NOI18N
        jPanel1.add(certificatePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 640, 360));

        btnPrint.setBackground(new java.awt.Color(153, 255, 255));
        btnPrint.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        btnPrint.setText("PRINT");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        jPanel1.add(btnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 380, 180, -1));

        btnClose.setBackground(new java.awt.Color(153, 255, 255));
        btnClose.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        btnClose.setText("CLOSE");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        jPanel1.add(btnClose, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 380, 160, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/backgroud.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, -10, 730, 450));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 10, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
        saveCertificate();

        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Certificate");

        job.setPrintable(new Printable() {
            @Override
            public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
                if (pageIndex > 0) {
                    return NO_SUCH_PAGE;
                }

                Graphics2D g2 = (Graphics2D) graphics;
                g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

                double panelWidth = certificatePanel.getWidth();
                double panelHeight = certificatePanel.getHeight();
                double printableWidth = pageFormat.getImageableWidth();
                double printableHeight = pageFormat.getImageableHeight();

                double scale = Math.min(printableWidth / panelWidth, printableHeight / panelHeight);
                g2.scale(scale, scale);
                certificatePanel.printAll(g2);
                return PAGE_EXISTS;
            }
        });

        if (job.printDialog()) {
            try {
                job.print();
                JOptionPane.showMessageDialog(this, "Certificate sent to printer.");
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Print error: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnPrintActionPerformed

   
  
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
            java.util.logging.Logger.getLogger(CertificateForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CertificateForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CertificateForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CertificateForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CertificateForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnPrint;
    private javax.swing.JLabel certificatePanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBody;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblOrg;
    private javax.swing.JLabel lblPresentedTo;
    private javax.swing.JLabel lblRecipientName;
    private javax.swing.JLabel lblScholarshipName;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
