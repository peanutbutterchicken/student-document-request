
package main.view.staff;

import main.view.admin.*;
import DAO.RequestDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import main.models.User;

public class StaffDashBoardPanel extends javax.swing.JPanel {
    
    private RequestDAO requestDAO;
    private UserDAO userDAO;
    
    public StaffDashBoardPanel() {
        requestDAO = new RequestDAO();
        
        initComponents();
        initPanelRadius();
        initIconContainerRadius();
        loadStaffData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlWelcomeContainer = new javax.swing.JPanel();
        lblDate = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblUserName = new javax.swing.JLabel();
        pnlWelcomeContainer1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        pnlActiveRequests = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lblActiveRequestCount = new javax.swing.JLabel();
        pnlIconContainer2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(245, 245, 245));
        setPreferredSize(new java.awt.Dimension(830, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlWelcomeContainer.setBackground(new java.awt.Color(0, 153, 0));
        pnlWelcomeContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDate.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        lblDate.setForeground(new java.awt.Color(255, 255, 255));
        lblDate.setText("Sunday, October 26, 2025");
        pnlWelcomeContainer.add(lblDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Welcome back,");
        pnlWelcomeContainer.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator1.setMinimumSize(new java.awt.Dimension(1, 1));
        pnlWelcomeContainer.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 53, 420, 10));

        lblUserName.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        lblUserName.setForeground(new java.awt.Color(255, 255, 255));
        lblUserName.setText("Firstname, Lastname");
        pnlWelcomeContainer.add(lblUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        add(pnlWelcomeContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 110));

        pnlWelcomeContainer1.setBackground(new java.awt.Color(109, 76, 65));
        pnlWelcomeContainer1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Sunday, October 26, 2025");
        pnlWelcomeContainer1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel5.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Welcome back,");
        pnlWelcomeContainer1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jSeparator2.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator2.setMinimumSize(new java.awt.Dimension(1, 1));
        pnlWelcomeContainer1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 53, 420, 10));

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Firstname, Lastname");
        pnlWelcomeContainer1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        add(pnlWelcomeContainer1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 110));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("PDM System | Copyright 2025 Pambayang Dalubhasan ng Marilao | Document Request System");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 570, -1, -1));

        pnlActiveRequests.setBackground(new java.awt.Color(255, 255, 255));
        pnlActiveRequests.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        pnlActiveRequests.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 190, 70));

        lblActiveRequestCount.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblActiveRequestCount.setForeground(new java.awt.Color(0, 153, 0));
        lblActiveRequestCount.setText("00");
        pnlActiveRequests.add(lblActiveRequestCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 52, -1, 30));

        pnlIconContainer2.setBackground(new java.awt.Color(0, 153, 0));
        pnlIconContainer2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel5.setBackground(new java.awt.Color(0, 153, 0));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlIconContainer2.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/heat.png"))); // NOI18N
        jLabel18.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlIconContainer2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        pnlActiveRequests.add(pnlIconContainer2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel16.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel16.setText("requests awaiting  to check");
        pnlActiveRequests.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        jLabel17.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel17.setText("Active Requests");
        pnlActiveRequests.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        add(pnlActiveRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 280, 120));
    }// </editor-fold>//GEN-END:initComponents
    public void loadStaffData(){
        loadUserName();
        loadDate();
        loadActiveRequestCount();
    }
    
    private void loadUserName(){
        User currentUser = User.getCurrentUser();
        if(currentUser != null){
            String username = User.getCurrentUser().getFirstname() + " " + User.getCurrentUser().getLastname();
            lblUserName.setText(username);
        }
        else {
            lblUserName.setText("User Admin");
        }
        
    }
    
    private void loadDate(){
        LocalDate today = LocalDate.now();
        
        // Format it as "Sunday, Oct 26, 2025"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMM dd, yyyy");
        String formattedDate = today.format(formatter);
        lblDate.setText(formattedDate);
    }
    
    private void loadActiveRequestCount(){
        requestDAO = new RequestDAO();
        lblActiveRequestCount.setText(String.valueOf(requestDAO.getActiveRequestCount()));
    }
    
    private void initPanelRadius(){
        pnlWelcomeContainer.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        pnlActiveRequests.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
    }
    
    private void initIconContainerRadius(){
        pnlIconContainer2.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblActiveRequestCount;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnlActiveRequests;
    private javax.swing.JPanel pnlIconContainer2;
    private javax.swing.JPanel pnlWelcomeContainer;
    private javax.swing.JPanel pnlWelcomeContainer1;
    // End of variables declaration//GEN-END:variables
}
