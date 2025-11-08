
package main.view.admin.cards;

import DAO.PaymentCredentialDAO;
import main.models.PaymentCredential;
import raven.toast.Notifications;

public class SetupPaymentCredential extends javax.swing.JPanel {

    String accountName = "";
    String accountNumber = "";
    String paymentMethod = "";
    public SetupPaymentCredential(String accountName, String accountNumber, String paymentMethod) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.paymentMethod = paymentMethod;
        initComponents();
        initPaymentCredentials();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtAccNum = new javax.swing.JTextField();
        txtPaymentMethod = new javax.swing.JTextField();
        txtAccName = new javax.swing.JTextField();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Account name:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 90, -1));

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel2.setText("Account number:");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel1.setText("  Payment Method:");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 110, 20));

        txtAccNum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAccNumActionPerformed(evt);
            }
        });
        add(txtAccNum, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 58, 210, -1));
        add(txtPaymentMethod, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 98, 210, -1));

        txtAccName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAccNameActionPerformed(evt);
            }
        });
        add(txtAccName, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 210, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void txtAccNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAccNameActionPerformed
        txtAccName.setText(accountName);
        txtAccNum.setText(accountNumber);
    }//GEN-LAST:event_txtAccNameActionPerformed

    private void txtAccNumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAccNumActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAccNumActionPerformed
    
    public String getTxtAccName(){
        return txtAccName.getText();
    }
    public String getTxtAccNum(){
        return txtAccNum.getText();
    }
    
    public String getTxtPaymentMethod(){
        return txtPaymentMethod.getText();
    }
    
    private void initPaymentCredentials(){
        PaymentCredentialDAO dao = new PaymentCredentialDAO();
        PaymentCredential cred = dao.getPaymentCredentials();
        if(cred != null){
            txtAccName.setText(cred.getAccountName());
            txtAccNum.setText(cred.getGcashNumber());
            txtPaymentMethod.setText(cred.getPaymentMethod());
        }
        else {
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Set-up your Payment Credentials!");
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txtAccName;
    private javax.swing.JTextField txtAccNum;
    private javax.swing.JTextField txtPaymentMethod;
    // End of variables declaration//GEN-END:variables
}
