
package main.view.staff;

import main.view.general.GeneralAuditPanel;
import main.view.general.GeneralCoursePanel;
import main.view.general.GeneralDocumentPanel;
import main.view.general.GeneralReportsPanel;
import raven.popup.GlassPanePopup;
import raven.toast.Notifications;

public class StaffMainFrame extends javax.swing.JFrame {


    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    private StaffDashBoardPanel staffDashBoardPanel;
    private StaffRequestPanel staffRequestPanel;
    
    private GeneralReportsPanel generalReportsPanel;
    private GeneralAuditPanel generalAuditPanel;
    private GeneralCoursePanel generalCoursePanel;
    private GeneralDocumentPanel generalDocumentPanel; 
    
    public StaffMainFrame() {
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
        staffSideBarPanel = new main.view.staff.StaffSideBarPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlMainContent.setLayout(new java.awt.CardLayout());
        getContentPane().add(pnlMainContent, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 0, 830, 600));
        getContentPane().add(staffSideBarPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, -1));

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
            java.util.logging.Logger.getLogger(StaffMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StaffMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StaffMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StaffMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StaffMainFrame().setVisible(true);
            }
        });
    }
    private void initPanels(){
        staffDashBoardPanel = new StaffDashBoardPanel();
        staffRequestPanel = new StaffRequestPanel();
        
        generalReportsPanel = new GeneralReportsPanel();
        generalAuditPanel = new GeneralAuditPanel();
        generalCoursePanel = new GeneralCoursePanel();
        generalDocumentPanel = new GeneralDocumentPanel();    
        
        pnlMainContent.add(generalReportsPanel, "generalReportsPanel");
        pnlMainContent.add(staffDashBoardPanel, "staffDashBoardPanel");
        pnlMainContent.add(staffRequestPanel, "staffRequestPanel");
        pnlMainContent.add(generalAuditPanel, "generalAuditPanel");
        pnlMainContent.add(generalDocumentPanel, "generalDocumentPanel");
        pnlMainContent.add(generalCoursePanel, "generalCoursePanel");
        
        showPanel("staffDashBoardPanel"); 
    }
    
    private void setupNavigationListener(){
        staffSideBarPanel.setNavigationListener(destination -> showPanel(destination));
    }
    
    private void showPanel(String name){
        java.awt.CardLayout layout = (java.awt.CardLayout) pnlMainContent.getLayout();
        layout.show(pnlMainContent, name);
        
        if("staffDashBoardPanel".equals(name) && staffDashBoardPanel != null){
            staffDashBoardPanel.loadStaffData();
        }
        
        if("staffRequestPanel".equals(name) && staffRequestPanel != null){
            staffRequestPanel.loadAllRequestSummaryForStaff();
        }
        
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
    private javax.swing.JPanel pnlMainContent;
    private main.view.staff.StaffSideBarPanel staffSideBarPanel;
    // End of variables declaration//GEN-END:variables
}
