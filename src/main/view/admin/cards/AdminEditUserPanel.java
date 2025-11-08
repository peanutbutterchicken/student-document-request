
package main.view.admin.cards;

import DAO.RoleDAO;
import DAO.UserDAO;
import DAO.UserStatusDAO;
import java.util.List;
import main.controller.EmailServiceController;
import main.controller.SignUpController;
import main.models.Role;
import main.models.User;
import main.models.UserStatus;

public class AdminEditUserPanel extends javax.swing.JPanel {
    
    SignUpController signUpController;
    UserDAO userDAO;

    public AdminEditUserPanel(User user) {
        initComponents();
        loadRole();
        loadUserStatus(user);
        loadUser(user);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtFName = new javax.swing.JTextField();
        txtLName = new javax.swing.JTextField();
        txtMName = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        cmbRole = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtCurrentRole = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbUserStatus = new javax.swing.JComboBox<>();
        txtCurrentStatus = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("New User Status:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 70, -1, -1));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("First name:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 70, 20));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Last name:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, 70, 20));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Middle name: ");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, 20));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Email:");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, -1, 20));
        add(txtFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 340, 30));
        add(txtLName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 340, 30));
        add(txtMName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 340, 30));
        add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 340, 30));

        add(cmbRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 30, 150, 30));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("New Role:");
        add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 10, -1, -1));

        txtCurrentRole.setEditable(false);
        add(txtCurrentRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 160, 30));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Current User Status:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        add(cmbUserStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 150, 30));

        txtCurrentStatus.setEditable(false);
        txtCurrentStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCurrentStatusActionPerformed(evt);
            }
        });
        add(txtCurrentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 160, 30));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Current Role:");
        add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void txtCurrentStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCurrentStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCurrentStatusActionPerformed

    public String isFieldsValid(String fname, String lname, String mname, String email){
        signUpController = new SignUpController();
        userDAO = new UserDAO();
        
        if(txtFName.getText().isEmpty() || txtLName.getText().isEmpty() || txtMName.getText().isEmpty() || txtEmail.getText().isEmpty()){
            return "EMPTY_FIELDS";
        }
        if(!signUpController.isValidName(fname, lname, mname)){
            return "INVALID_NAME";
        }
        else if(!EmailServiceController.isEmailValid(email)){
            return "INVALID_EMAIL";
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
    
    private void loadRole(){
        RoleDAO roleDAO = new RoleDAO();
        List<Role> roles = roleDAO.getRoles();
        
        cmbRole.removeAllItems();
        for(Role role: roles){
            cmbRole.addItem(role);
        }  
    }
    
    private void loadUserStatus(User user){
        UserStatusDAO dao = new UserStatusDAO();
        List<UserStatus> stats = dao.getAllUserStatusName();
        
        cmbUserStatus.removeAllItems();
        for(UserStatus stat : stats){
            cmbUserStatus.addItem(stat);
        }
    }
    
    
    public int getSelectedUserStatusId(){
        UserStatus selectedStatus = (UserStatus) cmbUserStatus.getSelectedItem();
        int selectedStatusId = selectedStatus.getId();
        return selectedStatusId;
    }
    
    public int getSelectedRoleId(){
        Role selectedRole = (Role) cmbRole.getSelectedItem();
        int selectedRoleId = selectedRole.getId();
        return selectedRoleId;
    }
    
    private void loadUser(User user){
        txtCurrentRole.setText(user.getRolename());
        txtCurrentStatus.setText(user.getStatus());
        txtFName.setText(user.getFirstname());
        txtLName.setText(user.getLastname());
        txtMName.setText(user.getMiddlename());
        txtEmail.setText(user.getEmail());
    }
    
    public User getUpdatedUser(){
        if(isFieldsValid(txtFName.getText(), txtLName.getText(), txtMName.getText(), txtEmail.getText()).equals("VALID")){
            User user = new User();
            user.setRoleId(getSelectedRoleId());
            user.setStatusId(getSelectedUserStatusId());
            user.setFirstname(txtFName.getText());
            user.setLastname(txtLName.getText());
            user.setMiddlename(txtMName.getText());
            user.setEmail(txtEmail.getText());
            System.out.println(isFieldsValid(txtFName.getText(), txtLName.getText(), txtMName.getText(), txtEmail.getText()));
            return user;
        }
        return null;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Object> cmbRole;
    private javax.swing.JComboBox<Object> cmbUserStatus;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtCurrentRole;
    private javax.swing.JTextField txtCurrentStatus;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFName;
    private javax.swing.JTextField txtLName;
    private javax.swing.JTextField txtMName;
    // End of variables declaration//GEN-END:variables
}
