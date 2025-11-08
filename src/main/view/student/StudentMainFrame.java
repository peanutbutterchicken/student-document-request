
package main.view.student;

import raven.popup.GlassPanePopup;
import raven.toast.Notifications;

public class StudentMainFrame extends javax.swing.JFrame {

    private StudentRequestPanel studentRequestPanel;
    private StudentDashBoardPanel studentDashBoardPanel;
    
    public interface NavigationListener{
        void onNavigate(String destination);
    }
    
    private NavigationListener listener;
     
    public void setNavigationListener(NavigationListener listener){
        this.listener = listener;
    }
    
    public StudentMainFrame() {
        initComponents();
        initPanels();
        setupNavigationListener();
        GlassPanePopup.install(this);
        Notifications.getInstance().setJFrame(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        studentSideBarPanel1 = new main.view.student.StudentSideBarPanel();
        pnlMainContent = new javax.swing.JPanel();
        studentSideBarPanel = new main.view.student.StudentSideBarPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1024, 600));
        setMinimumSize(new java.awt.Dimension(1024, 600));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlMainContent.setMaximumSize(new java.awt.Dimension(830, 600));
        pnlMainContent.setLayout(new java.awt.CardLayout());
        getContentPane().add(pnlMainContent, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 0, 830, 600));
        getContentPane().add(studentSideBarPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(StudentMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentMainFrame().setVisible(true);
            }
        });
    }
    private void initPanels(){
        studentRequestPanel = new StudentRequestPanel();
        studentDashBoardPanel = new StudentDashBoardPanel();
        
        pnlMainContent.add(studentRequestPanel, "studentRequestPanel");
        pnlMainContent.add(studentDashBoardPanel, "studentDashBoardPanel");
        
        showPanel("studentDashBoardPanel"); 
    }
    
    private void setupNavigationListener(){
        studentSideBarPanel.setNavigationListener(destination -> showPanel(destination));
    }
    
    private void showPanel(String name){
        java.awt.CardLayout layout = (java.awt.CardLayout) pnlMainContent.getLayout();
        layout.show(pnlMainContent, name);
        
        if("studentDashBoardPanel".equals(name) && studentDashBoardPanel != null){
            studentDashBoardPanel.loadRequestStatuses();
        }
        
        if("studentRequestPanel".equals(name) && studentRequestPanel != null){
            studentRequestPanel.loadAllRequestSummary();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlMainContent;
    private main.view.student.StudentSideBarPanel studentSideBarPanel;
    private main.view.student.StudentSideBarPanel studentSideBarPanel1;
    // End of variables declaration//GEN-END:variables
}
