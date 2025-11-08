
package main.view.general.cards;

import DAO.DocumentDAO;
import java.util.List;
import main.models.Document;
import main.models.DocumentStatus;

public class GeneralEditDocumentPanel extends javax.swing.JPanel {

    public GeneralEditDocumentPanel(Document doc) {
        initComponents();
        loadDocument(doc);
        loadDocumentStatus();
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
        jLabel10 = new javax.swing.JLabel();
        txtCurrentStatus = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Document type:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 90, 20));
        add(txtType, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 340, 30));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("Document description:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 130, 20));
        add(txtDescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 340, 30));
        add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 340, 30));

        jLabel9.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel9.setText("Change Status to:");
        add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 130, 20));

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel10.setText("Document price:");
        add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 130, 20));

        txtCurrentStatus.setEditable(false);
        add(txtCurrentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 32, 150, 30));

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel11.setText("Document Status:");
        add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 130, 20));

        add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 32, 150, 30));
    }// </editor-fold>//GEN-END:initComponents
    
    private void loadDocument(Document doc){
        txtType.setText(doc.getName());
        txtDescription.setText(doc.getDescription());
        txtPrice.setText(String.valueOf(doc.getPrice()));
        txtCurrentStatus.setText(doc.getStatus());
    }
    
    private void loadDocumentStatus(){
        DocumentDAO dao = new DocumentDAO();
        List<DocumentStatus> stats = dao.getAllDocumentStatus();
        for(DocumentStatus stat : stats){
            cmbStatus.addItem(stat);
        }
    }
    
    public int getSelectedDocumentStatusId(){
        DocumentStatus selectedStatus = (DocumentStatus) cmbStatus.getSelectedItem();
        int selected = selectedStatus.getId();
        return selected;
    }
    
    public Document getUpdatedDocument(){
        Document doc = new Document();
        
        doc.setName(txtType.getText());
        doc.setDescription(txtDescription.getText());
        doc.setPrice(Integer.parseInt(txtPrice.getText()));
        doc.setStatusId(getSelectedDocumentStatusId());
        
        if(doc.getName().isEmpty()){
            System.out.println("Document doesnt contain required values!");
        }
        if(doc.getDescription().isEmpty()){
            doc.setDescription("");
        }
        return doc;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Object> cmbStatus;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtCurrentStatus;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtType;
    // End of variables declaration//GEN-END:variables
}
