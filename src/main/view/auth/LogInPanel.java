
package main.view.auth;

import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import main.models.User;
import main.controller.LogInController;
import main.controller.SignUpController;
import main.view.accounting.AccountingMainFrame;
import main.view.admin.AdminMainFrame;
import main.view.auth.cards.ChangePasswordPanel;
import main.view.staff.StaffMainFrame;
import main.view.student.StudentMainFrame;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;

public class LogInPanel extends javax.swing.JPanel {

    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
    
    private LogInController logInController;
    private SignUpController signUpController;
    
    private AdminMainFrame adminFrame;
    private AccountingMainFrame accountingFrame;
    private StaffMainFrame staffFrame;
    private StudentMainFrame studentFrame;
    
    private UserDAO userDAO;
    
    private ChangePasswordPanel changePasswordPanel;
   
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    public LogInPanel() {
        initComponents();
        initFlatStyle();
        logInController = new LogInController();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jOptionPane1 = new javax.swing.JOptionPane();
        pnlFormContainer = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlImageContainer = new javax.swing.JPanel();
        pnlLoginCred = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        lblPW = new javax.swing.JLabel();
        jpPW = new javax.swing.JPasswordField();
        jCheckBoxShowPassword = new javax.swing.JCheckBox();
        btnLogin = new javax.swing.JButton();
        lblFName = new javax.swing.JLabel();
        btnSwitchToSignUp = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(900, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlFormContainer.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormContainer.setPreferredSize(new java.awt.Dimension(450, 600));
        pnlFormContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/fih.png"))); // NOI18N
        pnlFormContainer.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 600));

        add(pnlFormContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 600));

        pnlImageContainer.setBackground(new java.awt.Color(245, 245, 245));
        pnlImageContainer.setPreferredSize(new java.awt.Dimension(450, 600));
        pnlImageContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlLoginCred.setBackground(new java.awt.Color(255, 255, 255));
        pnlLoginCred.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblTitle.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(0, 153, 51));
        lblTitle.setText("LOG IN TO YOUR ACCOUNT");
        pnlLoginCred.add(lblTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 30, -1, -1));

        txtEmail.setSelectionColor(new java.awt.Color(109, 76, 65));
        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        pnlLoginCred.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 30));

        lblEmail.setBackground(new java.awt.Color(255, 255, 255));
        lblEmail.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(0, 153, 51));
        lblEmail.setText("Email:");
        pnlLoginCred.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, 30));

        lblPW.setBackground(new java.awt.Color(255, 255, 255));
        lblPW.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        lblPW.setForeground(new java.awt.Color(0, 153, 51));
        lblPW.setText("Password:");
        pnlLoginCred.add(lblPW, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, -1, 30));

        jpPW.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jpPWKeyPressed(evt);
            }
        });
        pnlLoginCred.add(jpPW, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 240, 30));

        jCheckBoxShowPassword.setFont(new java.awt.Font("Roboto", 0, 11)); // NOI18N
        jCheckBoxShowPassword.setForeground(new java.awt.Color(0, 153, 51));
        jCheckBoxShowPassword.setText("Show password");
        jCheckBoxShowPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBoxShowPasswordActionPerformed(evt);
            }
        });
        pnlLoginCred.add(jCheckBoxShowPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 110, -1));

        btnLogin.setBackground(new java.awt.Color(0, 153, 51));
        btnLogin.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Log in");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        pnlLoginCred.add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 240, 40));

        lblFName.setBackground(new java.awt.Color(255, 255, 255));
        lblFName.setFont(new java.awt.Font("Roboto", 0, 10)); // NOI18N
        lblFName.setText("Don't have an account?");
        pnlLoginCred.add(lblFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 300, -1, 30));

        btnSwitchToSignUp.setBackground(new java.awt.Color(16, 25, 84));
        btnSwitchToSignUp.setFont(new java.awt.Font("Roboto", 0, 10)); // NOI18N
        btnSwitchToSignUp.setForeground(new java.awt.Color(0, 153, 51));
        btnSwitchToSignUp.setText("Sign up");
        btnSwitchToSignUp.setBorder(null);
        btnSwitchToSignUp.setBorderPainted(false);
        btnSwitchToSignUp.setContentAreaFilled(false);
        btnSwitchToSignUp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnSwitchToSignUp.setDefaultCapable(false);
        btnSwitchToSignUp.setFocusable(false);
        btnSwitchToSignUp.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnSwitchToSignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSwitchToSignUpActionPerformed(evt);
            }
        });
        pnlLoginCred.add(btnSwitchToSignUp, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 300, 70, 30));
        pnlLoginCred.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, -50, -1, -1));

        pnlImageContainer.add(pnlLoginCred, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 300, 340));

        add(pnlImageContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 0, 450, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        login();
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnSwitchToSignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSwitchToSignUpActionPerformed
        if(listener != null) listener.onNavigate("signup");
        ClearFields();
        uncheckShowPassword();
    }//GEN-LAST:event_btnSwitchToSignUpActionPerformed

    private void jCheckBoxShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxShowPasswordActionPerformed
        setCBoxShowPassword();
    }//GEN-LAST:event_jCheckBoxShowPasswordActionPerformed

    private void jpPWKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jpPWKeyPressed
        if(evt.getKeyCode() == KeyEvent.VK_ENTER){
            login();
        }
    }//GEN-LAST:event_jpPWKeyPressed
    
    private void login(){
        User user = new User(txtEmail.getText(), String.valueOf(jpPW.getPassword()));
        
        String result = logInController.UserFieldValidation(user);
        switch(result){
            case "EMPTY":
            JOptionPane.showMessageDialog(null, "Email or password cannot be empty.", "Log in", JOptionPane.WARNING_MESSAGE);
            break;

            case "INVALID EMAIL":
            JOptionPane.showMessageDialog(null, "Invalid email", "Log in", JOptionPane.WARNING_MESSAGE);
            break;
            
            case "No Registered Email":
            JOptionPane.showMessageDialog(null, result, "Log in", JOptionPane.WARNING_MESSAGE);
            break;
            
            case "Incorrect username or password":
            JOptionPane.showMessageDialog(null, result, "Log in", JOptionPane.WARNING_MESSAGE);
            break;

            case "SUCCESS":
            user.setPassword("");// clears password from memory for memory hygene.
            logInController.LogInUser(user);
            
            String status = User.getCurrentUser().getStatus();
                System.out.println(status);
                
            switch (status){
                case "Active":
                int role = logInController.getRole(User.getCurrentUser());
                System.out.println(role);
                ShowRoleView(role);
                break;
                
                case "Inactive":
                JOptionPane.showMessageDialog(null, "Account Status: Inactive\nPlease contact admin.", "Log in", JOptionPane.WARNING_MESSAGE);
                break;
                
                case "To_Change_Password":
                loadForceChangePasswordModal();
                break;
                
                default:
                JOptionPane.showMessageDialog(null, "Error User Status" + status , "Log in", JOptionPane.WARNING_MESSAGE);
                break;
            }
        }
    }
    
    private void loadForceChangePasswordModal(){
        changePasswordPanel = new ChangePasswordPanel();
        changePasswordPanel.setUserCurrentPassword(jpPW.getPassword());

        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Apply Changes"};
        GlassPanePopup.showPopup(new SimplePopupBorder(changePasswordPanel, "", actions, (pc, i) -> {
                if(i==1){
                    if (changePasswordPanel.pwFieldsValidated()) {
                        if (!changePasswordPanel.isNewMatchesConfirmPassword()) {
                            changePasswordPanel.RequirementWarning("Passwords don't match.");
                        } else if (changePasswordPanel.isCurrentMatchesNewPassword()) {
                            changePasswordPanel.RequirementWarning("New password must differ from current one.");
                        } else {
                            signUpController = new SignUpController();
                            userDAO = new UserDAO();

                            char[] newPassword = changePasswordPanel.getNewPassword();
                            String hash = signUpController.HashPassword(new String(newPassword));
                            userDAO.updateUserPasswordHash(hash, User.getCurrentUser().getId());
                            userDAO.updateUserStatus(1, User.getCurrentUser().getId());

                            Arrays.fill(newPassword, '\0');
                            ClearFields();
                            pc.closePopup();
                            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Change password success!");
                        }
                    } else {
                        changePasswordPanel.RequirementWarning("Password does not meet requirements.");
                    }
                }else{
                    pc.closePopup();
                }
            } 
        )); 
        
    }
    
    private void ClearFields(){
        txtEmail.setText("");
        jpPW.setText("");
    }
    
    private void setCBoxShowPassword(){
        if(jCheckBoxShowPassword.isSelected()){
            jpPW.setEchoChar((char)0);
        }
        else{
            jpPW.setEchoChar('\u2022');
        }
    }
    
    private void uncheckShowPassword(){
        if(jCheckBoxShowPassword.isSelected()){
            jCheckBoxShowPassword.doClick();
        }
    }
        
    private void ShowRoleView(int roleID){
        if(listener != null){
            switch(roleID){
                case 1: // admin
                    Window owner = SwingUtilities.getWindowAncestor(this);
                    owner = SwingUtilities.getWindowAncestor(this); 
                    if(owner != null){
                        owner.setVisible(false);
                    }
                    adminFrame = new AdminMainFrame();
                    adminFrame.setLocationRelativeTo(null);
                    adminFrame.setVisible(true);
                    break;
                case 2: // accounting
                    owner = SwingUtilities.getWindowAncestor(this);
                    if(owner != null){
                        owner.setVisible(false);
                    }
                    accountingFrame = new AccountingMainFrame();
                    accountingFrame.setLocationRelativeTo(null);
                    accountingFrame.setVisible(true);
                    break;
                case 3: // staff
                    owner = SwingUtilities.getWindowAncestor(this);
                    if(owner != null){
                        owner.setVisible(false);
                    }
                    staffFrame = new StaffMainFrame();
                    staffFrame.setLocationRelativeTo(null);
                    staffFrame.setVisible(true);
                    break;
                case 4: // student   
                    owner = SwingUtilities.getWindowAncestor(this);
                    if(owner != null){
                        owner.setVisible(false);
                    }
                    studentFrame = new StudentMainFrame();
                    studentFrame.setLocationRelativeTo(null);
                    studentFrame.setVisible(true);
                    break;
                default:
                    break;
            }
        } 
    }
    
    private void initFlatStyle(){
        pnlLoginCred.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 15;");
        
        txtEmail.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 10;"
                + "borderWidth: 2;"
                + "borderColor: #009933;"
                + "focusWidth: 0;"
                + "innerFocusWidth: 0;"
                + "focusedBorderColor: #009933;");
        
        jpPW.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 10;"
                + "borderWidth: 2;"
                + "borderColor: #009933;"
                + "focusWidth: 0;"
                + "innerFocusWidth: 0;"
                + "focusedBorderColor: #009933;");
        
        btnLogin.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        jCheckBoxShowPassword.putClientProperty(FlatClientProperties.STYLE, ""
                + "icon.focusWidth: 0;"
                + "icon.borderWidth: 2;"
                + "icon.borderColor: #009933;"
                + "icon.focusedBorderColor: #555;"
                + "icon.selectedBorderColor: #FFFFFF;"
                + "icon.checkmarkColor: #009933;;"
                + "icon.background: #f0f0f0;"
                + "icon.selectedBackground: #FFFFFF;"
                + "icon.arc: 6;"
        );  
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnSwitchToSignUp;
    private javax.swing.JCheckBox jCheckBoxShowPassword;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JOptionPane jOptionPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jpPW;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFName;
    private javax.swing.JLabel lblPW;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlFormContainer;
    private javax.swing.JPanel pnlImageContainer;
    private javax.swing.JPanel pnlLoginCred;
    private javax.swing.JTextField txtEmail;
    // End of variables declaration//GEN-END:variables
}
