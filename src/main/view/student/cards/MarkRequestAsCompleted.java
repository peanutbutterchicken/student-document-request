
package main.view.student.cards;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.SwingConstants;


public class MarkRequestAsCompleted extends javax.swing.JPanel{
    
    private String selectedAction;
    private boolean btnConfirmPressed = false;
    public MarkRequestAsCompleted() {
        initComponents();
        initButtonDesign(btnConfirm);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        btnConfirm = new javax.swing.JButton();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setMaximumSize(new java.awt.Dimension(500, 290));
        jPanel1.setMinimumSize(new java.awt.Dimension(500, 290));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel2.setText("By clicking 'Confirm', you acknowledge that you have received");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, -1));

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel3.setText("and finalized the requested documents, and you wish to mark this");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel4.setText("request as completed.");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 50, -1, -1));

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel1.setText("Please note that this action cannot be undone.");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 110, -1, -1));

        btnConfirm.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnConfirm.setText("Confirm");
        btnConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 150, 110, 40));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 210));
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmActionPerformed
        btnConfirmPressed = !btnConfirmPressed;
        setButtonSelected(btnConfirm, btnConfirmPressed);
        setSelectedAction(btnConfirmPressed ? "COMPLETED" : "");
    }//GEN-LAST:event_btnConfirmActionPerformed
    
    private void setSelectedAction(String action){
        this.selectedAction = action;
    }
    
    public String getSelectedAction(){
        return selectedAction;
    }
    
    private void initButtonDesign(JButton btn){
        FlatSVGIcon iconVerify = new FlatSVGIcon("main/view/resources/icons/accepted.svg");
        iconVerify.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.BLACK));
        btnConfirm.setHorizontalAlignment(SwingConstants.LEFT);
        btnConfirm.setIcon(iconVerify);
        
        btn.putClientProperty(FlatClientProperties.STYLE, ""
            + "arc:14;"
            + "background:#F2F2F2;"
            + "foreground:#000000;"
            + "focusWidth:0;"
            + "borderWidth:0;"
            + "innerFocusWidth:0;"
            + "iconTextGap:8;"
            + "margin:5,10,5,10;"
        );
    }
    
    private void setButtonSelected(JButton btn, boolean selected) {
        if(selected){
            btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#009933;"
                + "foreground:#FFFFFF;"
                + "arc:14;"
                + "focusWidth:0;"
                + "borderWidth:0;"
                + "innerFocusWidth:0;"
            );
            FlatSVGIcon selectedBtnIcon = (FlatSVGIcon) btn.getIcon();
            selectedBtnIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
            btn.setIcon(selectedBtnIcon);
        }
        else {
            btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:#F2F2F2;"
                + "foreground: #000000;"
                + "arc:14;"
                + "focusWidth:0;"
                + "borderWidth:0;"
                + "innerFocusWidth:0;"
            );
            FlatSVGIcon selectedBtnIcon = (FlatSVGIcon) btn.getIcon();
            selectedBtnIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.BLACK));
            btn.setIcon(selectedBtnIcon);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirm;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
