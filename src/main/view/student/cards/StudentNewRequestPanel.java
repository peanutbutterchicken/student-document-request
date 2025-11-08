
package main.view.student.cards;

import DAO.CourseDAO;
import DAO.DocumentDAO;
import DAO.ModeOfDeliveryDAO;
import DAO.PurposeDAO;
import DAO.StudentStatusDAO;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JTextField;
import main.models.Course;
import main.models.Document;
import main.models.ModeOfDelivery;
import main.models.Purpose;
import main.models.StudentStatus;
import main.models.User;

public class StudentNewRequestPanel extends javax.swing.JPanel {

    private List<Document> allDocuments;
    
    public StudentNewRequestPanel() {
        initComponents();
        init();
        loadDocuments();
        loadCourses();
        loadStudentStatus();
        loadPurpose();
        loadModeOfDelivery();
        loadEmail();
        loadUserName();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        label1 = new java.awt.Label();
        datePicker = new raven.datetime.component.date.DatePicker();
        jPanel2 = new javax.swing.JPanel();
        pnlRequester = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        txtFname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtLname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtMname = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtBplace = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbStudentStatus = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtStudentNo = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtPresentHomeAddress = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtSchLastAttended = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        cmbCourse = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        txtBdate = new javax.swing.JFormattedTextField();
        jLabel21 = new javax.swing.JLabel();
        txtAddOfSchLastAttended1 = new javax.swing.JTextField();
        txtContactNo = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        txtLastSemAttended = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        pnlRequester1 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        cmbMode = new javax.swing.JComboBox<>();
        cmbPurpose = new javax.swing.JComboBox<>();
        pnlRequester2 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jTextField15 = new javax.swing.JTextField();
        jComboBox6 = new javax.swing.JComboBox<>();
        jComboBox7 = new javax.swing.JComboBox<>();
        comboBoxMultiSelection = new util.ComboBoxMultiSelection();

        label1.setText("label1");

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(750, 500));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlRequester.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel1.setText("First name");
        pnlRequester.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel2.setText("Requester Details");
        pnlRequester.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        txtFname.setEnabled(false);
        pnlRequester.add(txtFname, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 48, 200, 20));

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Last name");
        pnlRequester.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        txtLname.setEnabled(false);
        pnlRequester.add(txtLname, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, 20));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Middle name");
        pnlRequester.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        txtMname.setEnabled(false);
        pnlRequester.add(txtMname, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 200, 20));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Birth place");
        pnlRequester.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));
        pnlRequester.add(txtBplace, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 200, 20));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Course");
        pnlRequester.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, -1, -1));

        pnlRequester.add(cmbStudentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 170, 200, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Student no.");
        pnlRequester.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 70, -1));
        pnlRequester.add(txtStudentNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 200, 20));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Present Home Address");
        pnlRequester.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, 20));
        pnlRequester.add(txtPresentHomeAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 50, 200, 20));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("Name of Sch. Last Atteneded");
        pnlRequester.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));
        pnlRequester.add(txtSchLastAttended, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 110, 200, 20));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Email");
        pnlRequester.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 200, 40, 20));

        txtEmail.setEnabled(false);
        pnlRequester.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 200, 200, 20));

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel11.setText("Address of Sch. Last Attended");
        pnlRequester.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, 170, 20));

        pnlRequester.add(cmbCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 200, -1));

        jLabel18.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel18.setText("Birth date");
        pnlRequester.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, -1));
        pnlRequester.add(txtBdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 200, -1));

        jLabel21.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel21.setText("Student Status");
        pnlRequester.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 170, 80, 20));
        pnlRequester.add(txtAddOfSchLastAttended1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 140, 200, 20));

        txtContactNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContactNoActionPerformed(evt);
            }
        });
        pnlRequester.add(txtContactNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 230, 200, 20));

        jLabel22.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel22.setText("Contact No.");
        pnlRequester.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 230, 70, 20));
        pnlRequester.add(txtLastSemAttended, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 80, 200, 20));

        jLabel23.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel23.setText("Last Sem/ Yr. Attended");
        pnlRequester.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, -1, -1));

        jPanel2.add(pnlRequester, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 710, 270));

        pnlRequester1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel12.setText("Purpose");
        pnlRequester1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, -1, -1));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel13.setText("Request Details");
        pnlRequester1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel14.setText("Document");
        pnlRequester1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 85, -1, 20));

        jLabel19.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel19.setText("Mode");
        pnlRequester1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, -1, -1));

        pnlRequester1.add(cmbMode, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 42, 200, 30));

        pnlRequester1.add(cmbPurpose, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 42, 200, 30));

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
        pnlRequester1.add(comboBoxMultiSelection, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, 30));

        jPanel2.add(pnlRequester1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 710, 130));

        add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 480));
    }// </editor-fold>//GEN-END:initComponents

    private void txtContactNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContactNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContactNoActionPerformed
    private void init(){
        datePicker.setCloseAfterSelected(true);
        datePicker.setEditor(txtBdate);
    }
    
    private void loadUserName(){
        User user = User.getCurrentUser();
        if(user == null){
            System.out.println("Current User is null");
            return;
        }
        txtFname.setText(user.getFirstname());
        txtLname.setText(user.getLastname());
        txtMname.setText(user.getMiddlename());
    }
    
    private void loadDocuments(){
        DocumentDAO documentDAO = new DocumentDAO();
        allDocuments = documentDAO.getAvailableDocuments();
        
        comboBoxMultiSelection.removeAllItems();
        for(Document doc: allDocuments){
            comboBoxMultiSelection.addItem(doc);
        }  
    }
    
    public List<Document> getSelectedDocuments(){
        return comboBoxMultiSelection.getSelectedItems();
    }
    
    private void loadCourses(){
        CourseDAO courseDAO = new CourseDAO();
        List<Course> courses = courseDAO.getAvailableCourse();
        
        cmbCourse.removeAllItems();
        for(Course course : courses){
            cmbCourse.addItem(course);
        }
    }
    
    public int getSelectedCourseID(){
        Course selectedCourse = (Course)cmbCourse.getSelectedItem();
        int selectedCourseID = selectedCourse.getID();
        return selectedCourseID;
    }
    
    private void loadStudentStatus(){
        StudentStatusDAO studentStatusDAO = new StudentStatusDAO();
        List<StudentStatus> studStat = studentStatusDAO.getAllStudentStatus();
        
        cmbStudentStatus.removeAllItems();
        for(StudentStatus stat : studStat){
            cmbStudentStatus.addItem(stat);
        }
    }
    
    public int getSelectedStudentStatusID(){
        StudentStatus selectedStudentStatus = (StudentStatus)cmbStudentStatus.getSelectedItem();
        int selectedStudentStatusID = selectedStudentStatus.getID();
        return selectedStudentStatusID;
    }
    
    private void loadPurpose(){
       PurposeDAO purposeDAO = new PurposeDAO();
       List<Purpose> purposes = purposeDAO.getAllPurpose();
        
        cmbPurpose.removeAllItems();
        for(Purpose purpose : purposes){
            cmbPurpose.addItem(purpose);
        }
    }
    
    public Purpose getSelectedPurpose(){
        Purpose selectedPurpose = (Purpose)cmbPurpose.getSelectedItem();
        return selectedPurpose;
    }
    
    public int getSelectedPurposeID(){
        Purpose selectedPurpose = (Purpose)cmbPurpose.getSelectedItem();
        int selectedPurposeID = selectedPurpose.getID();
        return selectedPurposeID;
    }
    
    private void loadModeOfDelivery(){
        ModeOfDeliveryDAO modeDAO = new ModeOfDeliveryDAO();
        List<ModeOfDelivery> modes = modeDAO.getAllModeOfDelivery();
        
        cmbMode.removeAllItems();
        for(ModeOfDelivery mode : modes){
            cmbMode.addItem(mode);
        }
    }
    
    public int getSelectedModeOfDeliveryID(){
        ModeOfDelivery selectedModeOfDelivery = (ModeOfDelivery)cmbMode.getSelectedItem();
        int selectedModeOfDeliveryID = selectedModeOfDelivery.getID();
        return selectedModeOfDeliveryID;
    }
    
    public String getBirthDate(){
        return txtBdate.getSelectedText();
    }
    
    private void loadEmail(){
        txtEmail.setText(User.getCurrentUser().getEmail());
    }
    
    public boolean validateNewRequestFields() {
    // Check if required text fields are empty
    if (getTxtStudentNo().isEmpty() ||
        getTxtBdate().isEmpty() ||
        getTxtBplace().isEmpty() ||
        getTxtPresentHomeAddress().isEmpty() ||
        getTxtSchLastAttended().isEmpty() ||
        getTxtAddOfSchLastAttended1().isEmpty()) {
        return false;
    }

    // Check if dropdowns or selections are made
    if (getSelectedCourseID() <= 0 ||
        getSelectedStudentStatusID() <= 0 ||
        getSelectedPurposeID() <= 0 ||
        getSelectedModeOfDeliveryID() <= 0) {
        return false;
    }
        // Check if at least one document is selected

    return !(getSelectedDocuments() == null ||
            getSelectedDocuments().isEmpty());
    }
    public String validateContactAndId(){
        
        if(!isValidPhoneNumber(txtContactNo) && !txtContactNo.getText().isEmpty()){
        return "Invalid contact number. It should start with 0 and have 10 digits (e.g. 09123456789)";
        }
    
        if(!isValidStudentID(txtStudentNo) && !txtStudentNo.getText().isEmpty()){
            return "Invalid student ID. It should be in the format: PDM-YYYY-DDDD (e.g., PDM-20XX-123456)";
        }
        return "valid";
    }
    
    public static boolean isValidPhoneNumber(JTextField textField) {
        String phoneRegex = "^(\\+63|0)9\\d{9}$";
        String input = textField.getText().trim();
        
        if (input.isEmpty()) {
            return false;
        }
        
        // Remove spaces and hyphens for validation
        String cleanInput = input.replaceAll("[\\s-]", "");
        
        return Pattern.matches(phoneRegex, cleanInput);
    }
    
    public static boolean isValidStudentID(JTextField textField) {
        String studentIDRegex = "^PDM-\\d{4}-\\d{6}$";
        String input = textField.getText().trim();
        
        if (input.isEmpty()) {
            return false;
        }
        
        return Pattern.matches(studentIDRegex, input);
    }
    
    // getter
    public String getTxtAddOfSchLastAttended1() {
        return txtAddOfSchLastAttended1.getText();
    }

    public String getTxtBdate() {
        return txtBdate.getText();
    }

    public String getTxtBplace() {
        return txtBplace.getText();
    }

    public String getTxtContactNo() {
        return txtContactNo.getText();
    }

    public String getTxtEmail() {
        return txtEmail.getText();
    }

    public String getTxtFname() {
        return txtFname.getText();
    }

    public String getTxtLastSemAttended() {
        return txtLastSemAttended.getText();
    }

    public String getTxtLname() {
        return txtLname.getText();
    }

    public String getTxtMname() {
        return txtMname.getText();
    }

    public String getTxtSchLastAttended() {
        return txtSchLastAttended.getText();
    }

    public String getTxtStudentNo() {
        return txtStudentNo.getText();
    }
    
    public String getTxtPresentHomeAddress(){
        return txtPresentHomeAddress.getText();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Object> cmbCourse;
    private javax.swing.JComboBox<Object> cmbMode;
    private javax.swing.JComboBox<Object> cmbPurpose;
    private javax.swing.JComboBox<Object> cmbStudentStatus;
    private util.ComboBoxMultiSelection comboBoxMultiSelection;
    private raven.datetime.component.date.DatePicker datePicker;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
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
    private javax.swing.JPanel pnlRequester;
    private javax.swing.JPanel pnlRequester1;
    private javax.swing.JPanel pnlRequester2;
    private javax.swing.JTextField txtAddOfSchLastAttended1;
    private javax.swing.JFormattedTextField txtBdate;
    private javax.swing.JTextField txtBplace;
    private javax.swing.JTextField txtContactNo;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFname;
    private javax.swing.JTextField txtLastSemAttended;
    private javax.swing.JTextField txtLname;
    private javax.swing.JTextField txtMname;
    private javax.swing.JTextField txtPresentHomeAddress;
    private javax.swing.JTextField txtSchLastAttended;
    private javax.swing.JTextField txtStudentNo;
    // End of variables declaration//GEN-END:variables
}
