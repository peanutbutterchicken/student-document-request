
package main.view.student;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import main.models.User;
import main.view.auth.AuthMainFrame;
import main.view.auth.cards.LogoutConfirmationPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;

public class StudentSideBarPanel extends javax.swing.JPanel {

    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    public StudentSideBarPanel() {
        initComponents();
        init();
        loadStudentData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pnlButtonContainer = new javax.swing.JPanel();
        btnDashBoard = new javax.swing.JButton();
        btnRequest = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();
        pnlAdminContainer = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        lblUserName = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(300, 600));
        setRequestFocusEnabled(false);
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(194, 600));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlButtonContainer.setBackground(new java.awt.Color(255, 255, 255));
        pnlButtonContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDashBoard.setBackground(new java.awt.Color(0, 153, 51));
        btnDashBoard.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnDashBoard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashBoard.setText("Dashboard");
        btnDashBoard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashBoardActionPerformed(evt);
            }
        });
        pnlButtonContainer.add(btnDashBoard, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 170, 40));

        btnRequest.setBackground(new java.awt.Color(0, 153, 51));
        btnRequest.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnRequest.setForeground(new java.awt.Color(255, 255, 255));
        btnRequest.setText("Request");
        btnRequest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRequestActionPerformed(evt);
            }
        });
        pnlButtonContainer.add(btnRequest, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 170, 40));

        jPanel1.add(pnlButtonContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 194, 410));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 153, 51));
        jLabel1.setText(" PDM - SDRS");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 110, -1));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(0, 153, 51));
        btnLogout.setText("Log out");
        btnLogout.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        jPanel3.add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 80, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 540, 194, 60));

        pnlAdminContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setBackground(new java.awt.Color(0, 153, 51));
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/accountcirclebrown.png"))); // NOI18N
        pnlAdminContainer.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 50, 50));

        lblRole.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        lblRole.setForeground(new java.awt.Color(102, 102, 102));
        lblRole.setText("User");
        pnlAdminContainer.add(lblRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, 100, 10));

        lblUserName.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        lblUserName.setText("First name, Last name");
        pnlAdminContainer.add(lblUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 120, -1));

        jPanel1.add(pnlAdminContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 194, 70));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 194, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashBoardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashBoardActionPerformed
        if(listener != null) listener.onNavigate("studentDashBoardPanel");
        setButtonSelected(btnDashBoard, true);
        setButtonSelected(btnRequest, false);
    }//GEN-LAST:event_btnDashBoardActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        loadLogoutConfirmationModal();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnRequestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRequestActionPerformed
        if(listener != null) listener.onNavigate("studentRequestPanel");
        setButtonSelected(btnDashBoard, false);
        setButtonSelected(btnRequest, true);
    }//GEN-LAST:event_btnRequestActionPerformed
    
    private void loadLogoutConfirmationModal(){
        LogoutConfirmationPanel panel = new LogoutConfirmationPanel();

        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Logout"};
        GlassPanePopup.showPopup(new SimplePopupBorder(panel, "", actions, (pc, i) -> {
                if(i==1){
                    logout();
                    pc.closePopup();
                }else{
                    pc.closePopup();
                }
            } 
        )); 
    }
    
    private void logout(){
        User.setCurrentUser(null); // for system hygene
        Window ancestor = SwingUtilities.getWindowAncestor(this);
        ancestor.dispose();
        AuthMainFrame authFrame = new AuthMainFrame();
        authFrame.setLocationRelativeTo(null);
        authFrame.setVisible(true);
    }
    
    private void loadStudentData(){
        loadUserName();
        loadUserRole();
    }
    private void loadUserName() {
        User currentUser = User.getCurrentUser();
        if (currentUser != null) {
            lblUserName.setText(currentUser.getFirstname() + " " + currentUser.getLastname());
        }
        else {
            lblUserName.setText("Student Name");
        }
    }
    
    private void loadUserRole(){
        User currentUser =  User.getCurrentUser();
        if(currentUser != null){
            lblRole.setText(currentUser.getRolename());
        }
        else{
            lblRole.setText("User Admin");
        }
        
    }
    
    private void init(){
        pnlButtonContainer.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 14;"
                + "background: #FFFFFF;");
        
        FlatSVGIcon iconDashBoard = new FlatSVGIcon("main/view/resources/icons/home.svg");
        btnDashBoard.setHorizontalAlignment(SwingConstants.LEFT);
        initButtonDesign(btnDashBoard);
        btnDashBoard.setIcon(iconDashBoard);
        
        FlatSVGIcon iconRequest = new FlatSVGIcon("main/view/resources/icons/docsearch.svg");
        btnRequest.setHorizontalAlignment(SwingConstants.LEFT);
        initButtonDesign(btnRequest);
        btnRequest.setIcon(iconRequest);
        
        // log out
        FlatSVGIcon iconExit = new FlatSVGIcon("main/view/resources/icons/exit.svg");
        iconExit.setColorFilter(new FlatSVGIcon.ColorFilter(c -> new Color(0,153,51)));
        btnLogout.setIcon(iconExit);
        
        setButtonSelected(btnDashBoard, true);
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
        if (selected) {
            btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#009933;" // 101954 eto yung prev bleu color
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

            // Black icon for unselected
            FlatSVGIcon icon = (FlatSVGIcon) btn.getIcon();
            icon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.BLACK));
            btn.setIcon(icon);
        }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashBoard;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRequest;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnlAdminContainer;
    private javax.swing.JPanel pnlButtonContainer;
    // End of variables declaration//GEN-END:variables
}
