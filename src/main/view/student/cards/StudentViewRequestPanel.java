
package main.view.student.cards;

import java.util.List;
import main.models.Document;
import main.models.Request;
import main.models.User;

public class StudentViewRequestPanel extends javax.swing.JPanel {

    private List<Document> selectedDocs;
    private Request req;
    private User requester;
    private List<Document> docs;
    
    public StudentViewRequestPanel(Request req, User requester, List<Document> doc) {
        initComponents(); 
        loadRequesterDetails(requester);
        loadRequestDetails(req);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        label1 = new java.awt.Label();
        datePicker = new raven.datetime.component.date.DatePicker();
        jPanel2 = new javax.swing.JPanel();
        pnlRequester = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        lblFName = new javax.swing.JLabel();
        lblLName = new javax.swing.JLabel();
        lblMName = new javax.swing.JLabel();
        lblAddOfSchoolLast = new javax.swing.JLabel();
        lblBDate = new javax.swing.JLabel();
        lblCourse = new javax.swing.JLabel();
        lblBPlace = new javax.swing.JLabel();
        lblPresentHomeAdd = new javax.swing.JLabel();
        lblLastSem = new javax.swing.JLabel();
        lblContactNo = new javax.swing.JLabel();
        lblNameOfSchoolLast = new javax.swing.JLabel();
        lblStudentStatus = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblStudentNo = new javax.swing.JLabel();
        pnlRequester1 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        lblRequestID = new javax.swing.JLabel();
        pnlRequester2 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jTextField15 = new javax.swing.JTextField();
        jComboBox6 = new javax.swing.JComboBox<>();
        jComboBox7 = new javax.swing.JComboBox<>();
        lblMode = new javax.swing.JLabel();
        lblPurpose = new javax.swing.JLabel();
        btnViewDocs = new javax.swing.JButton();
        lblRequestStatus = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();

        label1.setText("label1");

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(750, 500));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlRequester.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setText("Requester Details");
        pnlRequester.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Last name:");
        pnlRequester.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Middle name:");
        pnlRequester.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Birth place:");
        pnlRequester.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Course:");
        pnlRequester.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, -1, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Student no:");
        pnlRequester.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 70, -1));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Present Home Address:");
        pnlRequester.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, 20));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("Name of Sch. Last Atteneded:");
        pnlRequester.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Email:");
        pnlRequester.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 200, 40, 20));

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel11.setText("Address of Sch. Last Attended:");
        pnlRequester.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, 170, 20));

        jLabel18.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel18.setText("Birth date:");
        pnlRequester.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, -1));

        jLabel21.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel21.setText("Student Status:");
        pnlRequester.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(397, 170, -1, 20));

        jLabel22.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel22.setText("Contact No:");
        pnlRequester.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 230, 70, 20));

        jLabel23.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel23.setText("Last Sem/ Yr. Attended:");
        pnlRequester.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, -1, -1));

        jLabel24.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel24.setText("First name:");
        pnlRequester.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        lblFName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblFName.setForeground(new java.awt.Color(0, 153, 204));
        lblFName.setText("First name");
        pnlRequester.add(lblFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 180, -1));

        lblLName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblLName.setForeground(new java.awt.Color(0, 153, 204));
        lblLName.setText("First name");
        pnlRequester.add(lblLName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 180, -1));

        lblMName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblMName.setForeground(new java.awt.Color(0, 153, 204));
        lblMName.setText("First name");
        pnlRequester.add(lblMName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 180, -1));

        lblAddOfSchoolLast.setBackground(new java.awt.Color(255, 255, 255));
        lblAddOfSchoolLast.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblAddOfSchoolLast.setForeground(new java.awt.Color(0, 153, 204));
        lblAddOfSchoolLast.setText("First name");
        pnlRequester.add(lblAddOfSchoolLast, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 140, 180, 20));

        lblBDate.setBackground(new java.awt.Color(255, 255, 255));
        lblBDate.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblBDate.setForeground(new java.awt.Color(0, 153, 204));
        lblBDate.setText("First name");
        pnlRequester.add(lblBDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 180, -1));

        lblCourse.setBackground(new java.awt.Color(255, 255, 255));
        lblCourse.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblCourse.setForeground(new java.awt.Color(0, 153, 204));
        lblCourse.setText("First name");
        pnlRequester.add(lblCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 180, -1));

        lblBPlace.setBackground(new java.awt.Color(255, 255, 255));
        lblBPlace.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblBPlace.setForeground(new java.awt.Color(0, 153, 204));
        lblBPlace.setText("First name");
        pnlRequester.add(lblBPlace, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 180, -1));

        lblPresentHomeAdd.setBackground(new java.awt.Color(255, 255, 255));
        lblPresentHomeAdd.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPresentHomeAdd.setForeground(new java.awt.Color(0, 153, 204));
        lblPresentHomeAdd.setText("First name");
        pnlRequester.add(lblPresentHomeAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 50, 180, 20));

        lblLastSem.setBackground(new java.awt.Color(255, 255, 255));
        lblLastSem.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblLastSem.setForeground(new java.awt.Color(0, 153, 204));
        lblLastSem.setText("First name");
        pnlRequester.add(lblLastSem, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 80, 180, -1));

        lblContactNo.setBackground(new java.awt.Color(255, 255, 255));
        lblContactNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblContactNo.setForeground(new java.awt.Color(0, 153, 204));
        lblContactNo.setText("First name");
        pnlRequester.add(lblContactNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 230, 180, 20));

        lblNameOfSchoolLast.setBackground(new java.awt.Color(255, 255, 255));
        lblNameOfSchoolLast.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNameOfSchoolLast.setForeground(new java.awt.Color(0, 153, 204));
        lblNameOfSchoolLast.setText("First name");
        pnlRequester.add(lblNameOfSchoolLast, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 110, 180, -1));

        lblStudentStatus.setBackground(new java.awt.Color(255, 255, 255));
        lblStudentStatus.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentStatus.setForeground(new java.awt.Color(0, 153, 204));
        lblStudentStatus.setText("First name");
        pnlRequester.add(lblStudentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 170, 180, 20));

        lblEmail.setBackground(new java.awt.Color(255, 255, 255));
        lblEmail.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(0, 153, 204));
        lblEmail.setText("First name");
        pnlRequester.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 200, 180, 20));

        lblStudentNo.setBackground(new java.awt.Color(255, 255, 255));
        lblStudentNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentNo.setForeground(new java.awt.Color(0, 153, 204));
        lblStudentNo.setText("First name");
        pnlRequester.add(lblStudentNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 180, -1));

        jPanel2.add(pnlRequester, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 710, 270));

        pnlRequester1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel12.setText("Purpose:");
        pnlRequester1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, -1, -1));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel13.setText("Request Details");
        pnlRequester1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel14.setText("Document:");
        pnlRequester1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 85, -1, 20));

        lblRequestID.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblRequestID.setForeground(new java.awt.Color(0, 153, 204));
        lblRequestID.setText("0000");
        pnlRequester1.add(lblRequestID, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, -1, -1));

        pnlRequester2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel15.setText("Purpose");
        pnlRequester2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester2.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel16.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel16.setText("Request Details");
        pnlRequester2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel17.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel17.setText("Document");
        pnlRequester2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel20.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel20.setText("Mode");
        pnlRequester2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, -1));
        pnlRequester2.add(jTextField15, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 48, 200, 20));

        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester2.add(jComboBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, -1));

        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester2.add(jComboBox7, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 200, -1));

        pnlRequester1.add(pnlRequester2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 710, 240));

        lblMode.setBackground(new java.awt.Color(255, 255, 255));
        lblMode.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblMode.setForeground(new java.awt.Color(0, 153, 204));
        lblMode.setText("First name");
        pnlRequester1.add(lblMode, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 50, 180, -1));

        lblPurpose.setBackground(new java.awt.Color(255, 255, 255));
        lblPurpose.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPurpose.setForeground(new java.awt.Color(0, 153, 204));
        lblPurpose.setText("First name");
        pnlRequester1.add(lblPurpose, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 180, -1));

        btnViewDocs.setText("View Documents");
        btnViewDocs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewDocsActionPerformed(evt);
            }
        });
        pnlRequester1.add(btnViewDocs, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 130, 30));

        lblRequestStatus.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblRequestStatus.setForeground(new java.awt.Color(0, 153, 204));
        lblRequestStatus.setText("Request Status");
        pnlRequester1.add(lblRequestStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 90, 190, -1));

        jLabel26.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel26.setText("Request ID:");
        pnlRequester1.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

        jLabel27.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel27.setText("Mode:");
        pnlRequester1.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, -1, -1));

        jLabel28.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel28.setText("Request Status:");
        pnlRequester1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 90, 90, -1));

        jPanel2.add(pnlRequester1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 710, 130));

        add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 480));
    }// </editor-fold>//GEN-END:initComponents

    private void btnViewDocsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewDocsActionPerformed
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
    }//GEN-LAST:event_btnViewDocsActionPerformed

    private void loadRequestDetails(Request req){
        lblRequestID.setText(String.valueOf(req.getID()));
        lblBPlace.setText(req.getBirthPlace());
        lblBDate.setText(req.getBirthDate());
        lblCourse.setText(req.getCourseName());
        lblStudentNo.setText(req.getStudentNo());
        lblPresentHomeAdd.setText(req.getPresentHomeAdd());
        lblLastSem.setText(req.getLastSemAttended());
        lblNameOfSchoolLast.setText(req.getNameOfSchoolLastAttended());
        lblAddOfSchoolLast.setText(req.getAddressOfSchoolLastAttended());
        lblStudentStatus.setText(req.getStudentStatus());
        lblContactNo.setText(req.getContactNo());
        lblPurpose.setText(req.getPurposeType());
        lblMode.setText(req.getModeOfDeliveryType());
        lblRequestStatus.setText(req.getRequestStatus());
    
    }
    
    private void loadRequesterDetails(User requester){
        lblFName.setText(requester.getFirstname());
        lblMName.setText(requester.getMiddlename());
        lblLName.setText(requester.getLastname());
        lblEmail.setText(requester.getEmail());
    }
    
    public void setTxtDocRequested(List<Document> docs){
        this.selectedDocs = docs;

        if (docs == null || docs.isEmpty()) {
            btnViewDocs.setEnabled(false);
            btnViewDocs.setText("No Documents");
        } else {
            btnViewDocs.setEnabled(true);
            btnViewDocs.setText("View Documents (" + docs.size() + ")");
        }   
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnViewDocs;
    private raven.datetime.component.date.DatePicker datePicker;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTextField jTextField15;
    private java.awt.Label label1;
    private javax.swing.JLabel lblAddOfSchoolLast;
    private javax.swing.JLabel lblBDate;
    private javax.swing.JLabel lblBPlace;
    private javax.swing.JLabel lblContactNo;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFName;
    private javax.swing.JLabel lblLName;
    private javax.swing.JLabel lblLastSem;
    private javax.swing.JLabel lblMName;
    private javax.swing.JLabel lblMode;
    private javax.swing.JLabel lblNameOfSchoolLast;
    private javax.swing.JLabel lblPresentHomeAdd;
    private javax.swing.JLabel lblPurpose;
    private javax.swing.JLabel lblRequestID;
    private javax.swing.JLabel lblRequestStatus;
    private javax.swing.JLabel lblStudentNo;
    private javax.swing.JLabel lblStudentStatus;
    private javax.swing.JPanel pnlRequester;
    private javax.swing.JPanel pnlRequester1;
    private javax.swing.JPanel pnlRequester2;
    // End of variables declaration//GEN-END:variables
}
