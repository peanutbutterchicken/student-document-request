
package main.view.general.cards;

import main.models.Document;

public class GeneralEditDocumentPanel extends javax.swing.JPanel {

    public GeneralEditDocumentPanel(Document doc) {
        initComponents();
        loadDocument(doc);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        txtType = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        txtPrice = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Document type:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 90, 20));
        add(txtType, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 340, 30));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Document description:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 130, 20));
        add(txtDescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 340, 30));
        add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 340, 30));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("Document price:");
        add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 130, 20));
    }// </editor-fold>//GEN-END:initComponents
    
    private void loadDocument(Document doc){
        txtType.setText(doc.getName());
        txtDescription.setText(doc.getDescription());
        txtPrice.setText(String.valueOf(doc.getPrice()));
    }
    
    public Document getUpdatedDocument(){
        Document doc = new Document();
        
        doc.setName(txtType.getText());
        doc.setDescription(txtDescription.getText());
        doc.setPrice(Integer.parseInt(txtPrice.getText()));
        
        if(doc.getName().isEmpty()){
            System.out.println("Document doesnt contain required values!");
        }
        if(doc.getDescription().isEmpty()){
            doc.setDescription("");
        }
        return doc;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtType;
    // End of variables declaration//GEN-END:variables
}
