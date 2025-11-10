
package main.view.resources.components;

public class GenericModalPanel extends javax.swing.JPanel {
    
    public GenericModalPanel(String heading, String subheading) {
        initComponents();
        lblHeading.setText(heading);
        lblSubHeading.setText(subheading);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblIcon = new javax.swing.JLabel();
        lblSubHeading = new javax.swing.JLabel();
        lblHeading = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/working.png"))); // NOI18N
        add(lblIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 130, -1));

        lblSubHeading.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblSubHeading.setForeground(new java.awt.Color(102, 102, 102));
        lblSubHeading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubHeading.setText("Your custom notification sub-heading here");
        add(lblSubHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 420, -1));

        lblHeading.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        lblHeading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHeading.setText("Your custom notification text here");
        add(lblHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 420, 20));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblIcon;
    private javax.swing.JLabel lblSubHeading;
    // End of variables declaration//GEN-END:variables
}
