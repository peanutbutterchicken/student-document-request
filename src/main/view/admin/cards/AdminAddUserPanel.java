
package main.view.admin.cards;

import DAO.RoleDAO;
import DAO.UserDAO;
import java.util.List;
import main.controller.EmailServiceController;
import main.controller.SignUpController;
import main.models.Role;

public class AdminAddUserPanel extends javax.swing.JPanel {
    
    SignUpController signUpController;
    UserDAO userDAO;

    public AdminAddUserPanel() {
        initComponents();
        loadRole();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtFName = new javax.swing.JTextField();
        txtLName = new javax.swing.JTextField();
        txtMName = new javax.swing.JTextField();
        txtPW = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        cmbRole = new javax.swing.JComboBox<>();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Select Role:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("First name:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 70, 20));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Last name:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 70, 20));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Middle name: ");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, 20));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Email:");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, -1, 20));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Password:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, 20));
        add(txtFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 340, 30));
        add(txtLName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 340, 30));
        add(txtMName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 340, 30));
        add(txtPW, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, 340, 30));
        add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 340, 30));

        add(cmbRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 150, 30));
    }// </editor-fold>//GEN-END:initComponents

    public String validateFields(String fname, String lname, String mname, String email, String pw){
        signUpController = new SignUpController();
        userDAO = new UserDAO();
        
        if(txtFName.getText().isEmpty() || txtLName.getText().isEmpty() || txtMName.getText().isEmpty() || txtEmail.getText().isEmpty() || txtPW.getText().isEmpty()){
            return "EMPTY_FIELDS";
        }
        if(!signUpController.isValidName(fname, lname, mname)){
            return "INVALID_NAME";
        }
        else if(!signUpController.isPasswordValid(pw.toCharArray())){
            return "INVALID_PASSWORD";
        }
        else if(!EmailServiceController.isEmailValid(email)){
            return "INVALID_EMAIL";
        }
        else if(userDAO.isExistingEmail(email)){
            return "EMAIL_EXIST";
        }
        return "VALID";
    }
    

    public String getTxtEmail() {
        return txtEmail.getText();
    }

    public String getTxtFName() {
        return txtFName.getText();
    }

    public String getTxtLName() {
        return txtLName.getText();
    }
    
    public String getTxtMName(){
        return txtMName.getText();
    }
    
    public String getTxtEMail(){
        return txtEmail.getText();
    }
    
    public String getTxtPW(){
        return txtPW.getText();
    }
    
    private void loadRole(){
        RoleDAO roleDAO = new RoleDAO();
        List<Role> roles = roleDAO.getRoles();
        
        cmbRole.removeAllItems();
        for(Role role: roles){
            cmbRole.addItem(role);
        }  
    }
    
    public int getSelectedRoleId(){
        Role selectedRole = (Role) cmbRole.getSelectedItem();
        int selectedRoleId = selectedRole.getId();
        return selectedRoleId;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Object> cmbRole;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFName;
    private javax.swing.JTextField txtLName;
    private javax.swing.JTextField txtMName;
    private javax.swing.JTextField txtPW;
    // End of variables declaration//GEN-END:variables
}
