
package main.view.auth;

public class VerifySuccessPanel extends javax.swing.JPanel {
    
    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    public VerifySuccessPanel(String userEmail) {
        initComponents();
        lblUserEmail.setText(userEmail);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFormContainer = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblFName = new javax.swing.JLabel();
        lblNote1 = new javax.swing.JLabel();
        lblUserEmail = new javax.swing.JLabel();
        lblNote5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        pnlFormContainer1 = new javax.swing.JPanel();
        lblTitle1 = new javax.swing.JLabel();
        lblFName1 = new javax.swing.JLabel();
        btnProceedToLogin1 = new javax.swing.JButton();
        lblNote2 = new javax.swing.JLabel();
        lblNote3 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(450, 230));
        setMinimumSize(new java.awt.Dimension(450, 230));
        setPreferredSize(new java.awt.Dimension(450, 230));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlFormContainer.setMaximumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setMinimumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setPreferredSize(new java.awt.Dimension(450, 230));
        pnlFormContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/verified(1).png"))); // NOI18N
        pnlFormContainer.add(lblTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 30, 50, 50));

        lblFName.setBackground(new java.awt.Color(255, 255, 255));
        lblFName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFName.setForeground(new java.awt.Color(255, 255, 255));
        pnlFormContainer.add(lblFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 550, -1, 30));

        lblNote1.setBackground(new java.awt.Color(255, 255, 255));
        lblNote1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNote1.setText("has been verified. You can continue to the log in page");
        pnlFormContainer.add(lblNote1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 100, -1, 20));

        lblUserEmail.setBackground(new java.awt.Color(255, 255, 255));
        lblUserEmail.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblUserEmail.setForeground(new java.awt.Color(0, 153, 51));
        lblUserEmail.setText("sampleuser@gmail.com");
        pnlFormContainer.add(lblUserEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 80, 150, 30));

        lblNote5.setBackground(new java.awt.Color(255, 255, 255));
        lblNote5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNote5.setText("Congratulations your email");
        pnlFormContainer.add(lblNote5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 80, 150, 30));

        add(pnlFormContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 600));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(450, 230));
        jPanel1.setMinimumSize(new java.awt.Dimension(450, 230));
        jPanel1.setPreferredSize(new java.awt.Dimension(450, 230));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlFormContainer1.setMaximumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer1.setMinimumSize(new java.awt.Dimension(450, 230));
        pnlFormContainer1.setPreferredSize(new java.awt.Dimension(450, 230));
        pnlFormContainer1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitle1.setBackground(new java.awt.Color(255, 255, 255));
        lblTitle1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle1.setText("Email Verification Successful!");
        pnlFormContainer1.add(lblTitle1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, -1, -1));

        lblFName1.setBackground(new java.awt.Color(255, 255, 255));
        lblFName1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFName1.setForeground(new java.awt.Color(255, 255, 255));
        pnlFormContainer1.add(lblFName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 550, -1, 30));

        btnProceedToLogin1.setBackground(new java.awt.Color(154, 230, 32));
        btnProceedToLogin1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnProceedToLogin1.setForeground(new java.awt.Color(255, 255, 255));
        btnProceedToLogin1.setText("Proceed");
        btnProceedToLogin1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProceedToLogin1ActionPerformed(evt);
            }
        });
        pnlFormContainer1.add(btnProceedToLogin1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 90, 30));

        lblNote2.setBackground(new java.awt.Color(255, 255, 255));
        lblNote2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNote2.setText("Continue to Log in page:");
        pnlFormContainer1.add(lblNote2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, -1, 30));

        lblNote3.setBackground(new java.awt.Color(255, 255, 255));
        lblNote3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNote3.setText("sdhfsdhfkhskdhfhskdhfhsdhfhsdfhshdfjkshfhskdhfkhsdfhksfasd");
        pnlFormContainer1.add(lblNote3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, 30));

        jPanel1.add(pnlFormContainer1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 600));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnProceedToLogin1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProceedToLogin1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnProceedToLogin1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnProceedToLogin1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblFName;
    private javax.swing.JLabel lblFName1;
    private javax.swing.JLabel lblNote1;
    private javax.swing.JLabel lblNote2;
    private javax.swing.JLabel lblNote3;
    private javax.swing.JLabel lblNote5;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JLabel lblUserEmail;
    private javax.swing.JPanel pnlFormContainer;
    private javax.swing.JPanel pnlFormContainer1;
    // End of variables declaration//GEN-END:variables
}
