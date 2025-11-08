
package main.view.admin.cards;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.util.List;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import main.models.Document;
import main.models.Payment;
import main.models.Request;


public class AccountingPaymentVerificationPanel extends javax.swing.JPanel {
    List<Document> selectedDocs;
    private String selectedAction = "";
    
    public AccountingPaymentVerificationPanel(Request req, List<Document> docs) {
        initComponents();
        init();
        initRequest(req, docs);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblStudentNo = new javax.swing.JLabel();
        lblCourse = new javax.swing.JLabel();
        lblStudentStatus = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        lblTotalAmount = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnView = new javax.swing.JButton();
        lblMode = new javax.swing.JLabel();
        lblRequestID = new javax.swing.JLabel();
        lblPurpose = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        lblReferenceNo = new javax.swing.JLabel();
        lblAmount = new javax.swing.JLabel();
        lblDatePaid = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        btnReject = new javax.swing.JButton();
        btnVerify = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setText("Requester Summary");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 20));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 390, -1));

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel1.setText("Student Status:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Student Number:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Course:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel12.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel12.setText("Name:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, -1));

        lblName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblName.setText("First name Middlename, Lastname");
        jPanel1.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        lblStudentNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentNo.setText("PDM-0000-0000");
        jPanel1.add(lblStudentNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, -1, -1));

        lblCourse.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblCourse.setText("Course");
        jPanel1.add(lblCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        lblStudentStatus.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentStatus.setText("Status");
        jPanel1.add(lblStudentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, -1, -1));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 420, 130));

        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel6.setText("Request Details");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 20));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 390, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Mode of Delivery:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        lblTotalAmount.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblTotalAmount.setText("000,000.00");
        jPanel2.add(lblTotalAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(321, 40, 70, -1));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("Purpose:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Request for:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        btnView.setText("View Documents...");
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });
        jPanel2.add(btnView, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 80, 130, 20));

        lblMode.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblMode.setText("Mode of Delivery");
        jPanel2.add(lblMode, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, -1, -1));

        lblRequestID.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblRequestID.setText("Request ID");
        jPanel2.add(lblRequestID, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, -1, -1));

        lblPurpose.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPurpose.setText("Purpose");
        jPanel2.add(lblPurpose, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 60, -1, -1));

        jLabel13.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel13.setText("Request ID:");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, -1));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel14.setText("Total Amount:");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 40, -1, -1));

        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 420, 130));

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel11.setText("Payment Details");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 20));

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jPanel3.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 390, -1));

        lblReferenceNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblReferenceNo.setText("Reference Number");
        jPanel3.add(lblReferenceNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 40, -1, -1));

        lblAmount.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblAmount.setText("Amount");
        jPanel3.add(lblAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 60, -1, -1));

        lblDatePaid.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblDatePaid.setText("Date paid:");
        jPanel3.add(lblDatePaid, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 80, -1, -1));

        jLabel16.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel16.setText("Reference Number:");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, -1));

        jLabel17.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel17.setText("Amount:");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel18.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel18.setText("Date paid:");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jPanel4.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 420, 110));

        btnReject.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnReject.setText("REJECT");
        btnReject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRejectActionPerformed(evt);
            }
        });
        jPanel4.add(btnReject, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 420, 120, 40));

        btnVerify.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnVerify.setText("VERIFY");
        btnVerify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerifyActionPerformed(evt);
            }
        });
        jPanel4.add(btnVerify, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 420, 120, 40));

        add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 470));
    }// </editor-fold>//GEN-END:initComponents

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

    private void btnVerifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerifyActionPerformed
        setButtonSelected(btnVerify, true);
        setButtonSelected(btnReject, false);
        setSelectedAccountingAction("verified");
    }//GEN-LAST:event_btnVerifyActionPerformed

    private void btnRejectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRejectActionPerformed
        setButtonSelected(btnVerify, false);
        setButtonSelected(btnReject, true);
        setSelectedAccountingAction("rejected");
    }//GEN-LAST:event_btnRejectActionPerformed
    
    private void initRequest(Request req, List<Document> docs){
        double totalAmount = 0;
        for(Document doc : docs){
            totalAmount += doc.getPrice()*doc.getQuantity();
        }
        lblTotalAmount.setText(String.valueOf(totalAmount));
        lblStudentNo.setText(req.getStudentNo());
        lblCourse.setText(req.getCourseName());
        lblStudentStatus.setText(req.getStudentStatus());
        lblRequestID.setText(String.valueOf(req.getID()));
        lblPurpose.setText(req.getPurposeType());
        lblMode.setText(req.getModeOfDeliveryType());
    }
    
    public void setRequesterFullname(String fullname){
        lblName.setText(fullname);
    }
    
    public void setPaymentDetails(Payment payment){
        lblReferenceNo.setText(payment.getReferenceNo());
        lblAmount.setText(String.valueOf(payment.getAmount()));
        lblDatePaid.setText(payment.getDatePaid());
    }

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
    
    private void init(){
        FlatSVGIcon iconVerify = new FlatSVGIcon("main/view/resources/icons/accepted.svg");
        btnVerify.setHorizontalAlignment(SwingConstants.LEFT);
        initButtonDesign(btnVerify);
        btnVerify.setIcon(iconVerify);
        
        FlatSVGIcon iconReject = new FlatSVGIcon("main/view/resources/icons/rejected.svg");
        btnReject.setHorizontalAlignment(SwingConstants.LEFT);
        initButtonDesign(btnReject);
        btnReject.setIcon(iconReject);

    }
    
    private void initButtonDesign(JButton btn){
        btn.putClientProperty(FlatClientProperties.STYLE, ""
            + "arc:14;"
            + "background:#FFFFFF;"
            + "foreground:#000000;"
            + "focusWidth:0;"
            + "borderWidth:0;"
            + "innerFocusWidth:0;"
            + "iconTextGap:8;"
            + "margin:5,10,5,10;"
        );
    }
    
    private void setButtonSelected(JButton btn, boolean selected) {
        if (selected && btn == btnVerify) {
            btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#009933;"
                + "foreground:#FFFFFF;"
                + "arc:14;"
                + "focusWidth:0;"
                + "borderWidth:0;"
                + "innerFocusWidth:0;"
            );

            // White icon for selected
            FlatSVGIcon icon = (FlatSVGIcon) btn.getIcon();
            icon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
            btn.setIcon(icon);
        }
        else if(selected && btn == btnReject){
                btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#D85F5F;"
                + "foreground:#FFFFFF;"
                + "arc:14;"
                + "focusWidth:0;"
                + "borderWidth:0;"
                + "innerFocusWidth:0;"
            );

            // White icon for selected
            FlatSVGIcon icon = (FlatSVGIcon) btn.getIcon();
            icon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
            btn.setIcon(icon);
        }
        else {
            btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#FFFFFF;"
                + "foreground:#000000;"
                + "arc:20;"
                + "focusWidth:0;"
                + "borderWidth:0;"
                + "innerFocusWidth:0;"
            );
        }
    }
    
    public String getSelectedAccountingAction(){
        return selectedAction;
    }
    
    private void setSelectedAccountingAction(String action){
        selectedAction = action;
    }
    
    public boolean isFieldsEmpty(){
        if(selectedAction.isBlank()){
            return true;
        }
        return false;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReject;
    private javax.swing.JButton btnVerify;
    private javax.swing.JButton btnView;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel lblAmount;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblDatePaid;
    private javax.swing.JLabel lblMode;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPurpose;
    private javax.swing.JLabel lblReferenceNo;
    private javax.swing.JLabel lblRequestID;
    private javax.swing.JLabel lblStudentNo;
    private javax.swing.JLabel lblStudentStatus;
    private javax.swing.JLabel lblTotalAmount;
    // End of variables declaration//GEN-END:variables
}
