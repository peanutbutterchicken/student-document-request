
package main.view.auth;

import com.formdev.flatlaf.FlatClientProperties;
import javax.swing.JTextField;
import util.JTextFieldLimit;

public class VerifyEmailPanel extends javax.swing.JPanel {
    
    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    public VerifyEmailPanel(String userEmail) {
        initComponents();
        initLimitText();
        initTextBoxDesign(jtxtOTP1);
        initTextBoxDesign(jtxtOTP2);
        initTextBoxDesign(jtxtOTP3);
        initTextBoxDesign(jtxtOTP4);
        
        lblUserEmail.setText(userEmail);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFormContainer = new javax.swing.JPanel();
        jtxtOTP4 = new javax.swing.JTextField();
        lblFName = new javax.swing.JLabel();
        lblUserEmail = new javax.swing.JLabel();
        jtxtOTP1 = new javax.swing.JTextField();
        jtxtOTP2 = new javax.swing.JTextField();
        jtxtOTP3 = new javax.swing.JTextField();
        lblNote1 = new javax.swing.JLabel();
        lblNote2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(450, 230));
        setMinimumSize(new java.awt.Dimension(450, 230));
        setPreferredSize(new java.awt.Dimension(450, 230));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlFormContainer.setMaximumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setMinimumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setPreferredSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jtxtOTP4.setBackground(new java.awt.Color(242, 242, 242));
        jtxtOTP4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtOTP4ActionPerformed(evt);
            }
        });
        pnlFormContainer.add(jtxtOTP4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 100, 30, 30));

        lblFName.setBackground(new java.awt.Color(255, 255, 255));
        lblFName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFName.setForeground(new java.awt.Color(255, 255, 255));
        pnlFormContainer.add(lblFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 550, -1, 30));

        lblUserEmail.setBackground(new java.awt.Color(255, 255, 255));
        lblUserEmail.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblUserEmail.setForeground(new java.awt.Color(0, 153, 51));
        lblUserEmail.setText("sampleuser@gmail.com");
        pnlFormContainer.add(lblUserEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 50, 160, 30));

        jtxtOTP1.setBackground(new java.awt.Color(242, 242, 242));
        jtxtOTP1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtOTP1ActionPerformed(evt);
            }
        });
        pnlFormContainer.add(jtxtOTP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 30, 30));

        jtxtOTP2.setBackground(new java.awt.Color(242, 242, 242));
        jtxtOTP2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtOTP2ActionPerformed(evt);
            }
        });
        pnlFormContainer.add(jtxtOTP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 30, 30));

        jtxtOTP3.setBackground(new java.awt.Color(242, 242, 242));
        jtxtOTP3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtOTP3ActionPerformed(evt);
            }
        });
        pnlFormContainer.add(jtxtOTP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 100, 30, 30));

        lblNote1.setBackground(new java.awt.Color(255, 255, 255));
        lblNote1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNote1.setText("Enter the code below to confirm your email address");
        pnlFormContainer.add(lblNote1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, -1, 20));

        lblNote2.setBackground(new java.awt.Color(255, 255, 255));
        lblNote2.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNote2.setText("We emailed you a 4-Digit code to");
        pnlFormContainer.add(lblNote2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, -1, 30));

        add(pnlFormContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 470, 250));
    }// </editor-fold>//GEN-END:initComponents

    private void jtxtOTP3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtOTP3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtOTP3ActionPerformed

    private void jtxtOTP2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtOTP2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtOTP2ActionPerformed

    private void jtxtOTP1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtOTP1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtOTP1ActionPerformed
    
    public String getInputOTP(){
        String inputOTP = jtxtOTP1.getText() + jtxtOTP2.getText() + jtxtOTP3.getText() + jtxtOTP4.getText();
        return inputOTP;
    }
    
    private void jtxtOTP4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtOTP4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtOTP4ActionPerformed
    
    private void initLimitText(){
        jtxtOTP1.setDocument(new JTextFieldLimit(1));
        jtxtOTP2.setDocument(new JTextFieldLimit(1));
        jtxtOTP3.setDocument(new JTextFieldLimit(1));
        jtxtOTP4.setDocument(new JTextFieldLimit(1));
    }
    
    private void initTextBoxDesign(JTextField txtfield){
        txtfield.putClientProperty(FlatClientProperties.STYLE, ""
            + "arc: 10;"
            + "borderWidth: 2;"
            + "borderColor: #009933;"
            + "focusWidth: 0;"
            + "innerFocusWidth: 0;"
            + "focusedBorderColor: #009933;");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField jtxtOTP1;
    private javax.swing.JTextField jtxtOTP2;
    private javax.swing.JTextField jtxtOTP3;
    private javax.swing.JTextField jtxtOTP4;
    private javax.swing.JLabel lblFName;
    private javax.swing.JLabel lblNote1;
    private javax.swing.JLabel lblNote2;
    private javax.swing.JLabel lblUserEmail;
    private javax.swing.JPanel pnlFormContainer;
    // End of variables declaration//GEN-END:variables
}
