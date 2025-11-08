
package main.view.general;

import DAO.DocumentDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import main.models.Document;
import main.view.general.cards.GeneralAddDocumentPanel;
import main.view.general.cards.GeneralEditDocumentPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class GeneralDocumentPanel extends javax.swing.JPanel {

    private GeneralAddDocumentPanel generalAddDocumentPanel;
    private GeneralEditDocumentPanel generalEditDocumentPanel;
    
    private DocumentDAO documentDAO;
    
    public GeneralDocumentPanel() {
        initComponents();
        init();
        loadAllDocument();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnAdd = new util.ButtonAction();
        jtxtSearch = new javax.swing.JTextField();
        btnEdit = new util.ButtonAction();

        setBackground(new java.awt.Color(245, 245, 245));
        setPreferredSize(new java.awt.Dimension(830, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        jTable1.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        jTable1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null}
            },
            new String [] {
                "SELECT", "# ", "Document type", "Description", "Price", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(40);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(40);
            jTable1.getColumnModel().getColumn(1).setMinWidth(40);
            jTable1.getColumnModel().getColumn(1).setMaxWidth(40);
        }

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 790, 480));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        btnAdd.setBackground(new java.awt.Color(0, 153, 51));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add");
        btnAdd.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        jPanel3.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, 90, 30));

        jtxtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtxtSearchKeyReleased(evt);
            }
        });
        jPanel3.add(jtxtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 30));

        btnEdit.setBackground(new java.awt.Color(0, 153, 51));
        btnEdit.setForeground(new java.awt.Color(255, 255, 255));
        btnEdit.setText("Edit");
        btnEdit.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });
        jPanel3.add(btnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 10, 80, 30));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 530));
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        loadAddCoursePanel();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        List<Integer> ids = getSelectedDocumentId();
        documentDAO = new DocumentDAO();
        if(!ids.isEmpty()){
            if(ids.size() == 1){
                int id = ids.get(0);
                Document selectedDocument= documentDAO.getDocumentById(id);

                if(selectedDocument == null){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Document not found");
                    return;
                }
                else {                      
                    loadEditDocumentPanel(id, selectedDocument, documentDAO);
                }
            }
            else{
                Notifications.getInstance().show(Notifications.Type.WARNING, "Please select only one document");
            }
        }
        else{
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select a document to edit");
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
//        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased
    
    private void loadAddCoursePanel(){
        documentDAO = new DocumentDAO();
        
        generalAddDocumentPanel = new GeneralAddDocumentPanel();
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Add"};
        GlassPanePopup.showPopup(new SimplePopupBorder(generalAddDocumentPanel, "Add new document", actions, (pc, i) -> {
            if(i==1){
                Document document = new Document();
                document.setName(generalAddDocumentPanel.getNewDocument().getName());
                document.setDescription(generalAddDocumentPanel.getNewDocument().getDescription());
                document.setPrice(generalAddDocumentPanel.getNewDocument().getPrice());

                if(documentDAO.addDocument(document)){
                    Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Document added Successfully!");
                }
                else{
                    Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Failed adding document");
                }
                pc.closePopup();
                loadAllDocument();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private void loadEditDocumentPanel(int id, Document doc, DocumentDAO dao){
        generalEditDocumentPanel = new GeneralEditDocumentPanel(doc);
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Confirm Edit"};
        GlassPanePopup.showPopup(new SimplePopupBorder(generalEditDocumentPanel, "Edit document", actions, (pc, i) -> {
                if(i==1){
                    if(dao.updateDocumentById(generalEditDocumentPanel.getUpdatedDocument(), id)){
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Document Edit Success!");
                    }
                    else{
                        Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Document Edit Failed!");
                    }
                    loadAllDocument();
                    pc.closePopup();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private List<Integer> getSelectedDocumentId(){
        List<Integer> ids = new ArrayList<>();
        for(int i = 0 ; i < jTable1.getRowCount(); i++){
            if((boolean)jTable1.getValueAt(i, 0)){
               int id = (int) jTable1.getValueAt(i, 1);
               ids.add(id);
            }
        }
        return ids;
    }
    
//    private void search(String search){
//        try{
//            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
//            if(jTable1.isEditing()){
//                jTable1.getCellEditor().stopCellEditing();
//            }
//            model.setRowCount(0);
//            List<User> users = userDAO.search(search);
//            for (User user : users){
//                Object[] rowData = new Object[]{
//                    Boolean.FALSE,
//                    user.getId(),
//                    user.getRolename(),
//                    user.getFirstname(),
//                    user.getLastname(),
//                    user.getMiddlename(),
//                    user.getEmail()
//                };
//                model.addRow(rowData);
//            }
//        }
//        catch(Exception e){
//            e.printStackTrace();
//        }
//    }
//    

    public void loadAllDocument(){
        documentDAO = new DocumentDAO();
        List<Document> docs = documentDAO.getAllDocuments();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(Document doc : docs){
            Object[] rowData  = new Object[]{
                Boolean.FALSE,
                doc.getId(),
                doc.getName(),
                doc.getDescription(),
                doc.getPrice(),
                doc.getStatus()
            };
            model.addRow(rowData);
        }
    }
    
    private void init(){
        jTable1.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
        + "height:30;"
        + "hoverBackground:null;"
        + "pressedBackground:null;"
        + "separatorColor: $TableHeader.background;"
        + "font:bold;");
        
        jTable1.putClientProperty(FlatClientProperties.STYLE, ""
        + "rowHeight:30;"
        + "showHorizontalLines:true;"
        + "intercellSpacing:0,1;"
        + "cellFocusColor:$TableHeader.hoverBackground;"
        + "selectionBackground:$TableHeader.hoverBackground;" 
        + "selectionForeground: $Table.foreground;");
        
        jScrollPane1.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
        + "trackArc:999;"
        + "trackInsets:3,3,3,3;"
        + "thumbInsets:3,3,3,3;"
        + "background:$Table.background;");
        
        jTable1.getColumnModel().getColumn(0).setHeaderRenderer(new CheckBoxTableHeaderRenderer(jTable1, NORMAL));
        jTable1.getTableHeader().setDefaultRenderer(new TableHeaderAlignment(jTable1));
        
        jtxtSearch.putClientProperty(FlatClientProperties.STYLE, ""
        + "arc:15;"
        + "borderWidth:0;"
        + "focusWidth:0;"
        + "innerFocusWidth:0;"
        + "margin:5,20,5,20;"
        + "background:$Panel.background;");
        
        jtxtSearch.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search");
        jtxtSearch.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("main/view/resources/icons/search.svg"));
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private util.ButtonAction btnAdd;
    private util.ButtonAction btnEdit;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jtxtSearch;
    // End of variables declaration//GEN-END:variables
}
