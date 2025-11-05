
package main.view.resources.components;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.io.File;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class FileCard extends javax.swing.JPanel {

    private final File file;
    private final JPanel container;
    private final List<File> list;
    
    public FileCard(File file, JPanel container,List<File> list) {
        this.file = file;
        this.container = container;
        this.list = list;
        initComponents();
        initButtonDesign();
        initFileCard();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFileIcon = new javax.swing.JLabel();
        btnRemove = new javax.swing.JButton();
        lblFileName = new javax.swing.JLabel();

        setBackground(new java.awt.Color(0, 153, 51));
        setMaximumSize(new java.awt.Dimension(200, 45));
        setMinimumSize(new java.awt.Dimension(200, 45));
        setPreferredSize(new java.awt.Dimension(200, 45));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblFileIcon.setBackground(new java.awt.Color(102, 0, 0));
        add(lblFileIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 40));

        btnRemove.setBackground(new java.awt.Color(0, 153, 51));
        btnRemove.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveActionPerformed(evt);
            }
        });
        add(btnRemove, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, 20, 20));

        lblFileName.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        lblFileName.setForeground(new java.awt.Color(255, 255, 255));
        lblFileName.setText("File name");
        add(lblFileName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 120, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        list.remove(file);
        container.remove(this);
        container.revalidate();
        container.repaint();
    }//GEN-LAST:event_btnRemoveActionPerformed
        
    private void initButtonDesign(){
        this.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 15;");
        this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        FlatSVGIcon fileIcon = new FlatSVGIcon("main/view/resources/icons/docs_16.svg");
        fileIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
        lblFileIcon.setIcon(fileIcon);
        
        FlatSVGIcon closeIcon = new FlatSVGIcon("main/view/resources/icons/close_16.svg");
        closeIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
        btnRemove.setIcon(closeIcon);
    }
    
    private void initFileCard(){
        lblFileName.setText(file.getName());
    }
    
    public File getFile(){
        return file;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRemove;
    private javax.swing.JLabel lblFileIcon;
    private javax.swing.JLabel lblFileName;
    // End of variables declaration//GEN-END:variables
}
