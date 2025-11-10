
package main.view.auth.cards;

import com.formdev.flatlaf.FlatClientProperties;
import java.util.Arrays;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;
import javax.swing.Timer;
import main.view.auth.cards.components.PasswordChecker;
import main.view.auth.cards.components.WarningCard;

public class ChangePasswordPanel extends javax.swing.JPanel {
    
    // components
    private final PasswordChecker passwordChecker = new PasswordChecker();
    
    // valditate checks
    public boolean hasMinLength;
    public boolean hasUpperCase;
    public boolean hasDigit;
    public boolean hasSpecial;
    
    // others
    private char[] userCurrentPassword;
    
    public ChangePasswordPanel() {
        initComponents();
        initDesign();
        initPanelBoxContent();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        pnlIcon1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        pnlShow1 = new javax.swing.JPanel();
        tbtnShow3 = new javax.swing.JToggleButton();
        jLabel6 = new javax.swing.JLabel();
        jpwConfirm = new javax.swing.JPasswordField();
        jpwNew = new javax.swing.JPasswordField();
        pnlShow3 = new javax.swing.JPanel();
        tbtnShow2 = new javax.swing.JToggleButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        pnlBox = new javax.swing.JPanel();

        setMaximumSize(new java.awt.Dimension(389, 444));
        setMinimumSize(new java.awt.Dimension(389, 444));
        setPreferredSize(new java.awt.Dimension(389, 444));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel2.setText("Confirm New Password *");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, -1, 20));

        pnlIcon1.setBackground(new java.awt.Color(255, 255, 255));
        pnlIcon1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/lock_16.png"))); // NOI18N
        pnlIcon1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 30, 30));

        add(pnlIcon1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 30, 30));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel4.setText("Change Password");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 140, -1));

        pnlShow1.setBackground(new java.awt.Color(255, 255, 255));
        pnlShow1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbtnShow3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/visioff.png"))); // NOI18N
        tbtnShow3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tbtnShow3.setContentAreaFilled(false);
        tbtnShow3.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/vision.png"))); // NOI18N
        tbtnShow3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tbtnShow3ActionPerformed(evt);
            }
        });
        pnlShow1.add(tbtnShow3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 30));

        add(pnlShow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 160, 40, 30));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("New Password *");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, -1, -1));

        jpwConfirm.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jpwConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jpwConfirmActionPerformed(evt);
            }
        });
        add(jpwConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, 230, 30));

        jpwNew.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jpwNew.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jpwNewKeyTyped(evt);
            }
        });
        add(jpwNew, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, 230, 30));

        pnlShow3.setBackground(new java.awt.Color(255, 255, 255));
        pnlShow3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbtnShow2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/visioff.png"))); // NOI18N
        tbtnShow2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tbtnShow2.setContentAreaFilled(false);
        tbtnShow2.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/icons/vision.png"))); // NOI18N
        tbtnShow2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tbtnShow2ActionPerformed(evt);
            }
        });
        pnlShow3.add(tbtnShow2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 30));

        add(pnlShow3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 90, 40, 30));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 10, 30));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 10, 30));
        add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 280, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Update your password for enhanced security.");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 270, -1));

        pnlBox.setLayout(new javax.swing.BoxLayout(pnlBox, javax.swing.BoxLayout.LINE_AXIS));
        add(pnlBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 280, 200));
    }// </editor-fold>//GEN-END:initComponents

    private void tbtnShow2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnShow2ActionPerformed
        setCBoxShowPassword1(tbtnShow2, jpwNew);
    }//GEN-LAST:event_tbtnShow2ActionPerformed

    private void jpwConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jpwConfirmActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jpwConfirmActionPerformed

    private void tbtnShow3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbtnShow3ActionPerformed
        setCBoxShowPassword1(tbtnShow3, jpwConfirm);
    }//GEN-LAST:event_tbtnShow3ActionPerformed

    private void jpwNewKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jpwNewKeyTyped
        char[] pw = jpwNew.getPassword();
        String s = String.valueOf(pw);

        hasMinLength= s.length() >= 8;
        hasUpperCase = s.chars().anyMatch(Character::isUpperCase);
        hasDigit= s.chars().anyMatch(Character::isDigit);
        hasSpecial= s.matches(".*[!@#$%^&*()_\\-+=\\[\\]{};:'\"\\\\|,.<>\\/?].*");

        passwordChecker.contains8Characters(hasMinLength);
        passwordChecker.containsUpperCase(hasUpperCase);
        passwordChecker.containsNumber(hasDigit);
        passwordChecker.containsSpecialCharacter(hasSpecial);

        passwordChecker.revalidate();
        passwordChecker.repaint();
    }//GEN-LAST:event_jpwNewKeyTyped
    public void setUserCurrentPassword(char[] pw){
        this.userCurrentPassword = pw;
    }
    
    public char[] getNewPassword(){
        return jpwNew.getPassword();
    }
    
    public boolean pwFieldsValidated(){
        return hasMinLength 
                && hasUpperCase 
                && hasDigit 
                && hasSpecial;
    }
    
    public boolean isCurrentMatchesNewPassword(){
        return Arrays.equals(jpwNew.getPassword(), userCurrentPassword);
    }
    
    public boolean isNewMatchesConfirmPassword(){
        return Arrays.equals(jpwNew.getPassword(), jpwConfirm.getPassword());
    }
    
    public void RequirementWarning(String warning){
            WarningCard card = new WarningCard(warning);
            pnlBox.add(card);
            pnlBox.revalidate();
            pnlBox.repaint();

            Timer timer = new Timer(2000, e -> {
                pnlBox.remove(card);
                pnlBox.revalidate();
                pnlBox.repaint();
            });
            timer.setRepeats(false);
            timer.start();
    }
    
    private void initPanelBoxContent(){
        javax.swing.BoxLayout layout = new javax.swing.BoxLayout(pnlBox, javax.swing.BoxLayout.Y_AXIS);
        pnlBox.setLayout(layout);
        pnlBox.add(passwordChecker);
    }
    
    private void initDesign(){
        pnlIcon1.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 30;");
    
    }
    
    private void setCBoxShowPassword1(JToggleButton tbtn, JPasswordField jpw){
        if(tbtn.isSelected()){
            jpw.setEchoChar((char)0);
        }
        else{
            jpw.setEchoChar('\u2022');
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPasswordField jpwConfirm;
    private javax.swing.JPasswordField jpwNew;
    private javax.swing.JPanel pnlBox;
    private javax.swing.JPanel pnlIcon1;
    private javax.swing.JPanel pnlShow1;
    private javax.swing.JPanel pnlShow3;
    private javax.swing.JToggleButton tbtnShow2;
    private javax.swing.JToggleButton tbtnShow3;
    // End of variables declaration//GEN-END:variables
}
