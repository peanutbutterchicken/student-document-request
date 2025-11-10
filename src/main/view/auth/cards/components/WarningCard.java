
package main.view.auth.cards.components;

import com.formdev.flatlaf.FlatClientProperties;

public class WarningCard extends javax.swing.JPanel {
    private String text = "";
    
    public WarningCard(String text) {
        this.text = text;
        
        initComponents();
        initLabelText(text);
        this.putClientProperty(FlatClientProperties.STYLE, "" + "arc: 25;");
    }
    
    private void initLabelText(String text){
        lblText.setText(text);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblText = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 204, 204));
        setMaximumSize(new java.awt.Dimension(280, 50));
        setMinimumSize(new java.awt.Dimension(280, 50));
        setPreferredSize(new java.awt.Dimension(280, 50));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblText.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblText.setForeground(new java.awt.Color(204, 0, 0));
        lblText.setText("User password does not fullfill requirements.");
        add(lblText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, -4, -1, 60));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblText;
    // End of variables declaration//GEN-END:variables
}
