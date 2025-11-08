
package main.view.staff;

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
        pnlTotalCompleted = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        lblTotalCompleted = new javax.swing.JLabel();
        pnlIconContainer3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        pnlHandled = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        lblMyCompleted = new javax.swing.JLabel();
        pnlIconContainer4 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();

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
        jLabel16.setText("request/s awaiting  to check");
        pnlActiveRequests.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        jLabel17.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel17.setText("Active Requests");
        pnlActiveRequests.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        add(pnlActiveRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 280, 120));

        pnlTotalCompleted.setBackground(new java.awt.Color(255, 255, 255));
        pnlTotalCompleted.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        pnlTotalCompleted.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 190, 70));

        lblTotalCompleted.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblTotalCompleted.setForeground(new java.awt.Color(0, 153, 0));
        lblTotalCompleted.setText("00");
        pnlTotalCompleted.add(lblTotalCompleted, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 52, -1, 30));

        pnlIconContainer3.setBackground(new java.awt.Color(0, 153, 0));
        pnlIconContainer3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setBackground(new java.awt.Color(0, 153, 0));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlIconContainer3.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/heat.png"))); // NOI18N
        jLabel19.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlIconContainer3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        pnlTotalCompleted.add(pnlIconContainer3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel20.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel20.setText("completed request today");
        pnlTotalCompleted.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        jLabel21.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel21.setText("Total Completed Request");
        pnlTotalCompleted.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        add(pnlTotalCompleted, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 280, 120));

        pnlHandled.setBackground(new java.awt.Color(255, 255, 255));
        pnlHandled.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        pnlHandled.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 190, 70));

        lblMyCompleted.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblMyCompleted.setForeground(new java.awt.Color(0, 153, 0));
        lblMyCompleted.setText("00");
        pnlHandled.add(lblMyCompleted, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 52, -1, 30));

        pnlIconContainer4.setBackground(new java.awt.Color(0, 153, 0));
        pnlIconContainer4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setBackground(new java.awt.Color(0, 153, 0));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlIconContainer4.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/heat.png"))); // NOI18N
        jLabel22.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlIconContainer4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        pnlHandled.add(pnlIconContainer4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel23.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel23.setText("request/s handled today");
        pnlHandled.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        jLabel24.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel24.setText("Requests Handled");
        pnlHandled.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        add(pnlHandled, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, 280, 120));
    }// </editor-fold>//GEN-END:initComponents
    public void loadStaffData(){
        loadUserName();
        loadDate();
        loadCardsData();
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
    
    private void loadCardsData(){
        requestDAO = new RequestDAO();
        lblActiveRequestCount.setText(String.valueOf(requestDAO.getActiveRequestCount()));
        lblMyCompleted.setText(String.valueOf(requestDAO.getMyTotalCompletedRequestToday()));
        lblTotalCompleted.setText(String.valueOf(requestDAO.getTotalCompletedRequestToday()));
    }
    
    private void initPanelRadius(){
        pnlWelcomeContainer.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        pnlActiveRequests.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        pnlTotalCompleted.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        pnlHandled.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
    }
    
    private void initIconContainerRadius(){
        pnlIconContainer2.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        pnlIconContainer3.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        pnlIconContainer4.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblActiveRequestCount;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblMyCompleted;
    private javax.swing.JLabel lblTotalCompleted;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnlActiveRequests;
    private javax.swing.JPanel pnlHandled;
    private javax.swing.JPanel pnlIconContainer2;
    private javax.swing.JPanel pnlIconContainer3;
    private javax.swing.JPanel pnlIconContainer4;
    private javax.swing.JPanel pnlTotalCompleted;
    private javax.swing.JPanel pnlWelcomeContainer;
    private javax.swing.JPanel pnlWelcomeContainer1;
    // End of variables declaration//GEN-END:variables
}
