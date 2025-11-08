
package main.view.accounting;

import DAO.PaymentCredentialDAO;
import DAO.PaymentDAO;
import DAO.RequestDAO;
import com.formdev.flatlaf.FlatClientProperties;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import main.models.PaymentCredential;
import main.models.User;
import main.view.admin.cards.SetupPaymentCredential;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;

public class AccountingDashBoardPanel extends javax.swing.JPanel {
    
    private SetupPaymentCredential setupPaymentCredential;
    
    private PaymentDAO paymentDAO;
    private RequestDAO requestDAO;
    private PaymentCredentialDAO paymentCredentialDAO;
    private PaymentCredential paymentcred;
    private String accountName;
    private String accountNumber;
    
    public AccountingDashBoardPanel() {
        
        initComponents();
        initPanelRadius();
        initIconContainerRadius();
        loadDashboardData();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollBar1 = new javax.swing.JScrollBar();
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
        lblPendingPayments = new javax.swing.JLabel();
        pnlIconContainer2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        pnlActiveUsers = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        lblTotalRevenue = new javax.swing.JLabel();
        pnlIconContainer1 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        pnlQuick1 = new javax.swing.JPanel();
        pnlIconContainer3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();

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

        lblPendingPayments.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblPendingPayments.setForeground(new java.awt.Color(0, 153, 0));
        lblPendingPayments.setText("00");
        pnlActiveRequests.add(lblPendingPayments, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 52, -1, 30));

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
        jLabel16.setText("payments awaiting  to check");
        pnlActiveRequests.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        jLabel22.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel22.setText("Pending Verifications");
        pnlActiveRequests.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        add(pnlActiveRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 150, 280, 110));

        pnlActiveUsers.setBackground(new java.awt.Color(255, 255, 255));
        pnlActiveUsers.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setBackground(new java.awt.Color(0, 153, 0));
        jLabel15.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 153, 0));
        jLabel15.setText("₱");
        pnlActiveUsers.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 20, 40));

        lblTotalRevenue.setBackground(new java.awt.Color(0, 153, 0));
        lblTotalRevenue.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        lblTotalRevenue.setForeground(new java.awt.Color(0, 153, 0));
        lblTotalRevenue.setText("999,999.00");
        pnlActiveUsers.add(lblTotalRevenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 140, 40));

        pnlIconContainer1.setBackground(new java.awt.Color(0, 153, 0));
        pnlIconContainer1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(0, 153, 0));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlIconContainer1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jPanel11.setBackground(new java.awt.Color(0, 153, 0));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel12.setBackground(new java.awt.Color(0, 153, 0));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel11.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        pnlIconContainer1.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/finance.png"))); // NOI18N
        jLabel25.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlIconContainer1.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        pnlActiveUsers.add(pnlIconContainer1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel20.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel20.setText("Total Revenue Today");
        pnlActiveUsers.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 27, 140, 10));

        add(pnlActiveUsers, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 280, 110));

        pnlQuick1.setBackground(new java.awt.Color(255, 255, 255));
        pnlQuick1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlQuick1MouseClicked(evt);
            }
        });
        pnlQuick1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlIconContainer3.setBackground(new java.awt.Color(0, 153, 0));
        pnlIconContainer3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(0, 153, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlIconContainer3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jPanel9.setBackground(new java.awt.Color(0, 153, 0));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setBackground(new java.awt.Color(0, 153, 0));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel9.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        pnlIconContainer3.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 40, 40));

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/wallet.png"))); // NOI18N
        jLabel24.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlIconContainer3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 40));

        pnlQuick1.add(pnlIconContainer3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 40, 40));

        jLabel19.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(153, 153, 153));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("Settings");
        jLabel19.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel19.setInheritsPopupMenu(false);
        pnlQuick1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 100, 20));

        jLabel21.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Payment Credentials");
        jLabel21.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel21.setInheritsPopupMenu(false);
        pnlQuick1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 100, 20));

        add(pnlQuick1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 150, 100, 90));
    }// </editor-fold>//GEN-END:initComponents

    private void pnlQuick1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlQuick1MouseClicked
        editPaymentCredentials();
    }//GEN-LAST:event_pnlQuick1MouseClicked
    
    public void loadDashboardData(){
        initPaymentCredentials();
        loadUserName();
        loadDate();
        loadPendingPayments();
        loadTotalRevenue();
    }
        
    private void initPaymentCredentials(){
        paymentCredentialDAO = new PaymentCredentialDAO();
        paymentcred = paymentCredentialDAO.getPaymentCredentials();
        if(paymentcred != null){
            accountName = paymentcred.getAccountName();
            accountNumber = paymentcred.getGcashNumber();
        }
        else {
            accountName = "(No account name set)";
            accountNumber = "(No account number set)";
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Set-up your Payment Credentials!");
        }
    }
    
    private void editPaymentCredentials(){
        if(paymentcred == null){
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Set-up your Payment Credentials!");
            return;
        }
        SetupPaymentCredential modal = new SetupPaymentCredential(paymentcred.getAccountName(), paymentcred.getGcashNumber(), paymentcred.getPaymentMethod());
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Confirm"};
        GlassPanePopup.showPopup(new SimplePopupBorder(modal, "Set-up Payment Credentials", actions, (pc, i) -> {
                if(i==1){
                        paymentCredentialDAO = new PaymentCredentialDAO();
                        if(paymentCredentialDAO.setPaymentCredentials(modal.getTxtAccName(), modal.getTxtAccNum(), modal.getTxtPaymentMethod())){
                            Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Edit Success!");
                            pc.closePopup();
                            initPaymentCredentials();
                        }
                        else{
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Edit Failed!");
                            pc.closePopup();
                        }      
                }
                else {
                    pc.closePopup();
                }
            }));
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
    
    private void loadPendingPayments(){
        requestDAO = new RequestDAO();
        lblPendingPayments.setText(String.valueOf(requestDAO.getPendingPaymentCount()));
    }
    
    private void loadTotalRevenue(){
        paymentDAO = new PaymentDAO();
        lblTotalRevenue.setText(String.valueOf(paymentDAO.getTotalPaymentRevenueToday()));
    }
    
    private void initPanelRadius(){
        pnlWelcomeContainer.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        pnlActiveUsers.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        pnlActiveRequests.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
        pnlQuick1.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        
    }
    
    private void initIconContainerRadius(){
        pnlIconContainer1.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        
        pnlIconContainer2.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        
        pnlIconContainer3.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 40;");
        
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblPendingPayments;
    private javax.swing.JLabel lblTotalRevenue;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPanel pnlActiveRequests;
    private javax.swing.JPanel pnlActiveUsers;
    private javax.swing.JPanel pnlIconContainer1;
    private javax.swing.JPanel pnlIconContainer2;
    private javax.swing.JPanel pnlIconContainer3;
    private javax.swing.JPanel pnlQuick1;
    private javax.swing.JPanel pnlWelcomeContainer;
    private javax.swing.JPanel pnlWelcomeContainer1;
    // End of variables declaration//GEN-END:variables
}
