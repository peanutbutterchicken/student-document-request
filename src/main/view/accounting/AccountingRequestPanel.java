
package main.view.accounting;

import DAO.DocumentDAO;
import DAO.PaymentDAO;
import DAO.RequestDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import main.controller.RequestController;
import main.models.Document;
import main.models.Payment;
import main.models.Request;
import main.models.RequestSummary;
import main.models.User;
import main.view.admin.cards.AccountingPaymentVerificationPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class AccountingRequestPanel extends javax.swing.JPanel {

    private AccountingPaymentVerificationPanel accountingPaymentVerificationPanel;
    
    private RequestController requestController;
    private RequestDAO requestDAO;
    private DocumentDAO documentDAO;
    private PaymentDAO paymentDAO;
    private UserDAO userDAO;
    
    public AccountingRequestPanel() {
        initComponents();
        init();
        loadAllRequestSummaryForAccounting();     
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnRefreshList = new util.ButtonAction();
        jtxtSearch = new javax.swing.JTextField();
        btnOpen = new util.ButtonAction();
        jPanel1 = new javax.swing.JPanel();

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
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "SELECT", "# ", "Student No.", "Course", "Documents Requested", "Mode", "Date Requested", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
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
            jTable1.getColumnModel().getColumn(2).setMinWidth(125);
            jTable1.getColumnModel().getColumn(2).setMaxWidth(125);
            jTable1.getColumnModel().getColumn(3).setMinWidth(60);
            jTable1.getColumnModel().getColumn(3).setMaxWidth(60);
            jTable1.getColumnModel().getColumn(4).setMinWidth(180);
            jTable1.getColumnModel().getColumn(4).setMaxWidth(180);
            jTable1.getColumnModel().getColumn(5).setMinWidth(60);
            jTable1.getColumnModel().getColumn(5).setMaxWidth(60);
            jTable1.getColumnModel().getColumn(6).setMinWidth(125);
            jTable1.getColumnModel().getColumn(6).setMaxWidth(125);
        }

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 790, 270));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        btnRefreshList.setBackground(new java.awt.Color(0, 153, 51));
        btnRefreshList.setForeground(new java.awt.Color(255, 255, 255));
        btnRefreshList.setText("Refresh List");
        btnRefreshList.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnRefreshList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshListActionPerformed(evt);
            }
        });
        jPanel3.add(btnRefreshList, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 10, 110, 30));

        jtxtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtxtSearchKeyReleased(evt);
            }
        });
        jPanel3.add(jtxtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 30));

        btnOpen.setBackground(new java.awt.Color(0, 153, 51));
        btnOpen.setForeground(new java.awt.Color(255, 255, 255));
        btnOpen.setText("Open");
        btnOpen.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnOpen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOpenActionPerformed(evt);
            }
        });
        jPanel3.add(btnOpen, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 10, -1, 30));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 360));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 790, 140));
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshListActionPerformed
        loadAllRequestSummaryForAccounting();
    }//GEN-LAST:event_btnRefreshListActionPerformed

    private void btnOpenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOpenActionPerformed
        List<Integer> list = getSelectedRequest();
        
        requestDAO = new RequestDAO();
        documentDAO = new DocumentDAO();
        paymentDAO = new PaymentDAO();
        userDAO = new UserDAO();
        if(!list.isEmpty()){
            if(list.size() == 1){
                int id = list.get(0);
                Request req = requestDAO.getRequestByRequestId(id);
                List<Document> docs = documentDAO.getSelectedDocuments(id);
                Payment payment = paymentDAO.getPaymentByRequestId(id);
                User requester = userDAO.getRequesterDetails(id);
                
                String requesterFullname = requestDAO.getRequesterFullNameByRequestId(id);
                
                if(req == null){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Request not found");
                    return;
                }
                
                String status = req.getRequestStatus();
                
                if(status.equalsIgnoreCase("PAYMENT_SUBMITTED")){ 
                    loadPaymentVerification(req, docs, payment, requesterFullname);
                }
                else{
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Unsupported request status: " + status);
                }
            }
            else{
                Notifications.getInstance().show(Notifications.Type.WARNING, "Please select only one request");
            }
        }
        else{
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select a request to open");
        }
    }//GEN-LAST:event_btnOpenActionPerformed

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased
 
    private void search(String search){
        try{
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            if(jTable1.isEditing()){
                jTable1.getCellEditor().stopCellEditing();
            }
            model.setRowCount(0);
            List<RequestSummary> requests = requestDAO.search(search);
            for (RequestSummary rs : requests){
                Object[] rowData = new Object[]{
                    Boolean.FALSE,
                    rs.getId(),
                    rs.getStudentNo(),
                    rs.getCourseName(),
                    rs.getRequestedDocuments(),
                    rs.getModeType(),
                    rs.getCreatedAt(),
                    rs.getRequestStatus(),
                };
                model.addRow(rowData);
            }
        }
        catch(Exception e){
            e.printStackTrace();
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
    
    public void loadAllRequestSummaryForAccounting(){
        requestDAO = new RequestDAO();
        List<RequestSummary> summaries = requestDAO.loadAllRequestSummaryForAccounting();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(RequestSummary rs : summaries){
            Object[] rowData  = new Object[]{
                Boolean.FALSE,
                rs.getId(),
                rs.getStudentNo(),
                rs.getCourseName(),
                rs.getRequestedDocuments(),
                rs.getModeType(),
                rs.getCreatedAt(),
                rs.getRequestStatus(),   
            };
            model.addRow(rowData);
        }
    }
    
    private List<Integer> getSelectedRequest(){
        List<Integer> ids = new ArrayList<>();
        for(int i = 0 ; i < jTable1.getRowCount(); i++){
            if((boolean)jTable1.getValueAt(i, 0)){
               int id = (int) jTable1.getValueAt(i, 1);
               ids.add(id);
            }
        }
        return ids;
    }
    
   private void loadPaymentVerification(Request req, List<Document> docs, Payment payment, String requesterFullname){
        accountingPaymentVerificationPanel = new AccountingPaymentVerificationPanel(req);
        accountingPaymentVerificationPanel.setTxtDocRequested(docs);
        accountingPaymentVerificationPanel.setPaymentDetails(payment);
        accountingPaymentVerificationPanel.setRequesterFullname(requesterFullname);
        
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Confirm"};
        GlassPanePopup.showPopup(new SimplePopupBorder(accountingPaymentVerificationPanel, "Payment Verification", actions, (pc, i) -> {
                if(i==1){
                    if(!accountingPaymentVerificationPanel.isFieldsEmpty()) {
                        if(updateRequest(req, accountingPaymentVerificationPanel.getSelectedAccountingAction())){
                            Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Payment Verification Success!");
                        }
                        else{
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Payment Verification Failed!");
                        }
                        pc.closePopup();
                        loadAllRequestSummaryForAccounting();
                    }
                    else {
                        Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Please fill out all required fields before proceeding."
                        );
                    }             
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
   
   private boolean updateRequest(Request req, String action){
       requestController = new RequestController();
       if(requestController.AccountingUpdateRequestStatus(req.getID(), action)){
           if(requestController.AccountingNewRequestHistory(req.getID(), action, "")){
               return true;
           }
       }
      return false;
   }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private util.ButtonAction btnOpen;
    private util.ButtonAction btnRefreshList;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jtxtSearch;
    // End of variables declaration//GEN-END:variables
}
