
package main.view.auth.cards.components;

import java.awt.Color;

public class PasswordChecker extends javax.swing.JPanel {
    private static final Color OK_COLOR = new Color(51, 204, 0);
    private static final Color NEUTRAL_COLOR = new Color(102, 102, 102);
    
    public PasswordChecker() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel8 = new javax.swing.JLabel();
        lblUpper = new javax.swing.JLabel();
        lblNumber = new javax.swing.JLabel();
        lblSpecial = new javax.swing.JLabel();
        lbl8Char = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Password must contain;");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, -1));

        lblUpper.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblUpper.setForeground(new java.awt.Color(102, 102, 102));
        lblUpper.setText("- Atleast 1 uppercase");
        add(lblUpper, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 230, -1));

        lblNumber.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNumber.setForeground(new java.awt.Color(102, 102, 102));
        lblNumber.setText("- Atleast 1 number");
        add(lblNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 230, -1));

        lblSpecial.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblSpecial.setForeground(new java.awt.Color(102, 102, 102));
        lblSpecial.setText("- Atleast 1 special character");
        add(lblSpecial, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 230, -1));

        lbl8Char.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lbl8Char.setForeground(new java.awt.Color(102, 102, 102));
        lbl8Char.setText("- Atleast 8 characters");
        add(lbl8Char, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 240, -1));
    }// </editor-fold>//GEN-END:initComponents
    
    public void containsUpperCase(boolean ans) {
        lblUpper.setForeground(ans ? OK_COLOR : NEUTRAL_COLOR);
    }

    public void containsNumber(boolean ans) {
        lblNumber.setForeground(ans ? OK_COLOR : NEUTRAL_COLOR);
    }

    public void containsSpecialCharacter(boolean ans) {
        lblSpecial.setForeground(ans ? OK_COLOR : NEUTRAL_COLOR);
    }

    public void contains8Characters(boolean ans) {
        lbl8Char.setForeground(ans ? OK_COLOR : NEUTRAL_COLOR);
    }
    
    public void reset() {
        lblUpper.setForeground(NEUTRAL_COLOR);
        lblNumber.setForeground(NEUTRAL_COLOR);
        lblSpecial.setForeground(NEUTRAL_COLOR);
        lbl8Char.setForeground(NEUTRAL_COLOR);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel lbl8Char;
    private javax.swing.JLabel lblNumber;
    private javax.swing.JLabel lblSpecial;
    private javax.swing.JLabel lblUpper;
    // End of variables declaration//GEN-END:variables
}
