
package main.view.general.cards;

import main.models.Document;

public class GeneralAddDocumentPanel extends javax.swing.JPanel {

    public GeneralAddDocumentPanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Description (Optional):");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 150, 20));
        add(txtDescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 340, 30));
        add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 340, 30));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Document name:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 120, 20));
        add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 340, 30));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Document price:");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 150, 20));
    }// </editor-fold>//GEN-END:initComponents

    public Document getNewDocument(){
        Document document = new Document();
        document.setName(txtName.getText());
        document.setDescription(txtDescription.getText());
        document.setPrice(Integer.parseInt(txtPrice.getText()));
        
        if(document.getName().isEmpty() || document.getPrice() == 0){
            System.out.println("Document doesnt contain required values!");
            return null;
        }
        return document;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPrice;
    // End of variables declaration//GEN-END:variables
}
