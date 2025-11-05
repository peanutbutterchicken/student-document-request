
package main.view.student.cards;

import DAO.PaymentCredentialDAO;
import java.util.List;
import main.models.Document;
import main.models.PaymentCredential;
import raven.toast.Notifications;

public class StudentPaymentPanel extends javax.swing.JPanel {

    private List<Document> selectedDocs;
    
    public StudentPaymentPanel() {
        initComponents();
        loadPaymentCredentials();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datePicker = new raven.datetime.component.date.DatePicker();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtRefNo = new javax.swing.JTextField();
        txtAmount = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        lblGCashNo = new javax.swing.JLabel();
        lblPurpose = new javax.swing.JLabel();
        lblTotalFee = new javax.swing.JLabel();
        lblAccName = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnView = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel2.setText("via GCash.");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Please review your request and complete the payment");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 310, -1));

        jPanel.setBackground(new java.awt.Color(255, 255, 255));
        jPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Total Fee:");
        jPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));
        jPanel.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 360, 10));

        jLabel5.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel5.setText("Summary");
        jPanel.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, 40));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Purpose:");
        jPanel.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));
        jPanel.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 360, 10));
        jPanel.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 360, 10));

        jLabel9.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel9.setText("(Icon) Pay via GCash:");
        jPanel.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel11.setText("Account Name:");
        jPanel.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, -1, -1));

        jLabel12.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel12.setText("GCash No:");
        jPanel.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, -1, -1));

        jLabel13.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel13.setText("below.");
        jPanel.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, -1, -1));

        jLabel15.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel15.setText("GCash Reference No:");
        jPanel.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        jLabel16.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel16.setText("Amount Paid (P):");
        jPanel.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, -1, -1));

        txtRefNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRefNoActionPerformed(evt);
            }
        });
        jPanel.add(txtRefNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 310, 230, 20));

        txtAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAmountActionPerformed(evt);
            }
        });
        jPanel.add(txtAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 230, 20));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel14.setText("After payment, input your Reference Number, Amount, and Date");
        jPanel.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        lblGCashNo.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        lblGCashNo.setText("AAAAAAAAAAAAAAAAAAAAAAAAAAA");
        jPanel.add(lblGCashNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, 230, -1));

        lblPurpose.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        lblPurpose.setText("AAAAAAAAAAAAAAAAAAAAAAAAAAA");
        jPanel.add(lblPurpose, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, 230, -1));

        lblTotalFee.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        lblTotalFee.setText("AAAAAAAAAAAAAAAAAAAAAAAAAAA");
        jPanel.add(lblTotalFee, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 140, 230, -1));

        lblAccName.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        lblAccName.setText("AAAAAAAAAAAAAAAAAAAAAAAAAAA");
        jPanel.add(lblAccName, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 230, -1));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Document Requested:");
        jPanel.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        btnView.setText("View Documents");
        btnView.setToolTipText("");
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });
        jPanel.add(btnView, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 130, 30));

        add(jPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 410, 410));
    }// </editor-fold>//GEN-END:initComponents
   
    private void txtRefNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRefNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRefNoActionPerformed

    private void txtAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAmountActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewActionPerformed
        if (selectedDocs == null || selectedDocs.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "No documents selected.",
                "PDM-SDRS",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("<html><body style='width:250px;'>");
        sb.append("<b>Documents Requested:</b><br><br>");
        for (Document doc : selectedDocs) {
            sb.append("• ").append(doc.getName()).append("<br>");
        }
        sb.append("</body></html>");

        javax.swing.JOptionPane.showMessageDialog(this,
        sb.toString(),
        "PDM-SDRS",
        javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnViewActionPerformed
    
    // payment summary setters to-do: code clean up: shorten methods
    public void setTxtDocRequested(List<Document> docs){
        this.selectedDocs = docs;

        if (docs == null || docs.isEmpty()) {
            btnView.setEnabled(false);
            btnView.setText("No Documents");
        } else {
            btnView.setEnabled(true);
            btnView.setText("View Documents (" + docs.size() + ")");
        }
    }
    
    public void setTxtPurpose(String purp){
        lblPurpose.setText(purp);
    }
    
    public void setTxtTotalFee(String fee){
        lblTotalFee.setText(fee);
    }
    
    // payment getter
    public String getReferenceNo(){ return txtRefNo.getText(); } 
    
    public int getAmountPaid(){
        String text = txtAmount.getText().trim();
        if (text.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            Notifications.getInstance().show(
            Notifications.Type.WARNING,
            Notifications.Location.TOP_CENTER,
            "Invalid amount. Please enter a number."
        );
        return 0;
        }
    }
    
    // admin account, to-do: separate db and a module for settting this up.
    private void setTxtAccName(String name){
        lblAccName.setText(name);
    }
    
    private void setTxtGCashNo(String no){
        lblGCashNo.setText(no);
    }
    
    private void loadPaymentCredentials(){
        PaymentCredentialDAO dao = new PaymentCredentialDAO();
        PaymentCredential cred = dao.getPaymentCredentials();
        setTxtAccName(cred.getAccountName());
        setTxtGCashNo(cred.getGcashNumber());
    }
    
    public boolean validatePaymentFields() {
    if (getReferenceNo() == null || getReferenceNo().trim().isEmpty()) {
        return false;
    }
    return getAmountPaid() > 0;
}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnView;
    private raven.datetime.component.date.DatePicker datePicker;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel lblAccName;
    private javax.swing.JLabel lblGCashNo;
    private javax.swing.JLabel lblPurpose;
    private javax.swing.JLabel lblTotalFee;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JTextField txtRefNo;
    // End of variables declaration//GEN-END:variables
}
