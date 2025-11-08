
package main.view.accounting;

import main.view.general.GeneralAuditPanel;
import main.view.general.GeneralCoursePanel;
import main.view.general.GeneralDocumentPanel;
import main.view.general.GeneralReportsPanel;
import raven.popup.GlassPanePopup;
import raven.toast.Notifications;

public class AccountingMainFrame extends javax.swing.JFrame {

    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    private AccountingDashBoardPanel accountingDashBoardPanel;
    private AccountingRequestPanel accountingRequestPanel;
    private GeneralReportsPanel generalReportsPanel;
    private GeneralAuditPanel generalAuditPanel;
    private GeneralCoursePanel generalCoursePanel;
    private GeneralDocumentPanel generalDocumentPanel;
    
     
    public AccountingMainFrame() {
        initComponents();
        setupNavigationListener();
        initPanels();
        GlassPanePopup.install(this);
        Notifications.getInstance().setJFrame(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMainContent = new javax.swing.JPanel();
        accountingSideBarPanel = new main.view.accounting.AccountingSideBarPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlMainContent.setLayout(new java.awt.CardLayout());
        getContentPane().add(pnlMainContent, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 0, 830, 600));
        getContentPane().add(accountingSideBarPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AccountingMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AccountingMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AccountingMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AccountingMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AccountingMainFrame().setVisible(true);
            }
        });
    }
    private void initPanels(){
        accountingDashBoardPanel = new AccountingDashBoardPanel();
        accountingRequestPanel =  new AccountingRequestPanel();
        generalReportsPanel = new GeneralReportsPanel();
        generalAuditPanel = new GeneralAuditPanel();
        generalCoursePanel = new GeneralCoursePanel();
        generalDocumentPanel = new GeneralDocumentPanel();
        
        pnlMainContent.add(generalReportsPanel, "generalReportsPanel");
        pnlMainContent.add(accountingDashBoardPanel, "accountingDashBoardPanel");
        pnlMainContent.add(accountingRequestPanel, "accountingRequestPanel");
        pnlMainContent.add(generalAuditPanel, "generalAuditPanel");
        pnlMainContent.add(generalDocumentPanel, "generalDocumentPanel");
        pnlMainContent.add(generalCoursePanel, "generalCoursePanel");
        
        showPanel("accountingDashBoardPanel"); 
    }
    
    private void setupNavigationListener(){
        accountingSideBarPanel.setNavigationListener(destination -> showPanel(destination));
    }
    
    private void showPanel(String name){
        java.awt.CardLayout layout = (java.awt.CardLayout) pnlMainContent.getLayout();
        layout.show(pnlMainContent, name);
        
        // accounting role-specific data loads (upon dashboard module switching)
        if("accountingDashBoardPanel".equals(name) && accountingDashBoardPanel != null){
            accountingDashBoardPanel.loadDashboardData();
        }
        
        if("accountingRequestPanel".equals(name) && accountingRequestPanel != null){
            accountingRequestPanel.loadAllRequestSummaryForAccounting();
        }
        
        // general data loads
        if("generalAuditPanel".equals(name) && generalAuditPanel != null){
            generalAuditPanel.loadAllRequestHistory();
        }
        
        if("generalDocumentPanel".equals(name) && generalDocumentPanel != null){
            generalDocumentPanel.loadAllDocument();
        }
        
        if("generalCoursePanel".equals(name) && generalCoursePanel != null){
            generalCoursePanel.loadAllCourse();
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private main.view.accounting.AccountingSideBarPanel accountingSideBarPanel;
    private javax.swing.JPanel pnlMainContent;
    // End of variables declaration//GEN-END:variables
}
