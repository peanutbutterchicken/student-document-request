
package main.view.admin;

import DAO.DocumentDAO;
import DAO.PaymentDAO;
import DAO.RequestDAO;
import DAO.RequestHistoryDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import main.controller.EmailServiceController;
import main.controller.RequestController;
import main.models.Document;
import main.models.Payment;
import main.models.Request;
import main.models.RequestHistory;
import main.models.RequestSummary;
import main.models.User;
import main.view.admin.cards.AccountingPaymentVerificationPanel;
import main.view.admin.cards.StaffEmailProcessRequestPanel;
import main.view.resources.components.GenericModalPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class AdminRequestPanel extends javax.swing.JPanel {

    private AccountingPaymentVerificationPanel accountingPaymentVerificationPanel;
    private StaffEmailProcessRequestPanel staffEmailProcessRequestPanel;
    
    private RequestController requestController;
    private EmailServiceController emailController;
    private RequestDAO requestDAO;
    private DocumentDAO documentDAO;
    private PaymentDAO paymentDAO;
    private UserDAO userDAO;
    
    public AdminRequestPanel() {
        initComponents();
        init();
        initDAOs();
        loadAllRequestSummaryForAdmin();
// load all request whether to verify the payment or to process the request
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTableContainer = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnRefreshList = new util.ButtonAction();
        jtxtSearch = new javax.swing.JTextField();
        btnOpen = new util.ButtonAction();

        setBackground(new java.awt.Color(245, 245, 245));
        setPreferredSize(new java.awt.Dimension(830, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlTableContainer.setBackground(new java.awt.Color(255, 255, 255));
        pnlTableContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        pnlTableContainer.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 790, 480));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        pnlTableContainer.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        btnRefreshList.setBackground(new java.awt.Color(0, 153, 51));
        btnRefreshList.setForeground(new java.awt.Color(255, 255, 255));
        btnRefreshList.setText("Refresh List");
        btnRefreshList.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnRefreshList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshListActionPerformed(evt);
            }
        });
        pnlTableContainer.add(btnRefreshList, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 10, 110, 30));

        jtxtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtxtSearchKeyReleased(evt);
            }
        });
        pnlTableContainer.add(jtxtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 30));

        btnOpen.setBackground(new java.awt.Color(0, 153, 51));
        btnOpen.setForeground(new java.awt.Color(255, 255, 255));
        btnOpen.setText("Open");
        btnOpen.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnOpen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOpenActionPerformed(evt);
            }
        });
        pnlTableContainer.add(btnOpen, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 10, -1, 30));

        add(pnlTableContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 530));
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshListActionPerformed
        loadAllRequestSummaryForAdmin();
    }//GEN-LAST:event_btnRefreshListActionPerformed

    private void btnOpenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOpenActionPerformed
        List<Integer> ids = getSelectedRequest();
        
        if (ids.isEmpty()) {
           notifyWarning("Please select a request to open");
           return;
        }

        if (ids.size() > 1) {
           notifyWarning("Please select only one request");
           return;
        }
        
        int id = ids.get(0);
        
        Request req = requestDAO.getRequestByRequestId(id);
        if (req == null) {
           notifyWarning("Request not found");
           return;
        }
        
        List<Document> docs = documentDAO.getSelectedDocuments(id);
        Payment payment = paymentDAO.getPaymentByRequestId(id);
        User requester = userDAO.getRequesterDetails(id);
        String requesterFullname = requestDAO.getRequesterFullNameByRequestId(id);
        
        String status = req.getRequestStatus();
        String mode = req.getModeOfDeliveryType();
        System.out.println("DEBUG >> Status: '" + status + "'");
        System.out.println("DEBUG >> Mode: '" + mode + "'");
        
        switch(status.toUpperCase()){
            case "PAYMENT_SUBMITTED" -> loadPaymentVerification(req, docs, payment, requesterFullname);
            case "PAYMENT_VERIFIED" -> handlePaymentVerified (req, requester, docs, payment, mode, id);
            case "PROCESSING_DOCUMENT" -> handleProcessingDocument(req, requester, docs, payment, id);
            default -> notifyWarning("Unsupported request status: " + status);
        }
    }//GEN-LAST:event_btnOpenActionPerformed

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased
    
    private void initDAOs() {
       requestDAO = new RequestDAO();
       documentDAO = new DocumentDAO();
       paymentDAO = new PaymentDAO();
       userDAO = new UserDAO();
    }

    private void notifyWarning(String message) {
       Notifications.getInstance().show(Notifications.Type.WARNING, message);
    }
    
    private void handlePaymentVerified(Request req, User requester, List<Document> docs, Payment payment, String mode, int id) {

       if (mode.equalsIgnoreCase("pickup")) {
           // scheduler here if you want to add later
           return;
       }

        if (mode.equalsIgnoreCase("email")) {
            loadStaffEmailProcessRequestPanel(req, requester, docs, payment, requestDAO);
            requestDAO.updateRequestStatus(5, id); // 5 = processing_document
            requestDAO.addRequestHistory(id, 5, "");
            loadAllRequestSummaryForAdmin();
        } else {
            notifyWarning("Unknown request mode: " + mode);
        }
    }
    
    private void handleProcessingDocument(Request req, User requester, List<Document> docs, Payment payment, int id) {

       RequestHistoryDAO dao = new RequestHistoryDAO();
       RequestHistory history = dao.getRequestHistoryByRequestId(id);

       if (history != null && history.getChangedBy() == User.getCurrentUser().getId()) {
           loadStaffEmailProcessRequestPanel(req, requester, docs, payment, requestDAO);
       } else {
           loadGenericModal("Oops !!", ("This request is already being proccessed by " + history.getChangedByRoleAndName()));
       }
    }
    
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
        // panel container
        
        // designs here
        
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
    
    public void loadAllRequestSummaryForAdmin(){
        requestDAO = new RequestDAO();
        List<RequestSummary> summaries = requestDAO.loadAllRequestSummaryForAdmin();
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
        accountingPaymentVerificationPanel = new AccountingPaymentVerificationPanel(req, docs);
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
                        loadAllRequestSummaryForAdmin();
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
   
    private void loadStaffEmailProcessRequestPanel(Request req, User requester, List<Document> docs, Payment payment, RequestDAO requestDAO) {
        emailController = new EmailServiceController();

        staffEmailProcessRequestPanel = new StaffEmailProcessRequestPanel(req, requester, docs, payment);
        staffEmailProcessRequestPanel.setTxtDocRequested(docs);

        DefaultOption option = new DefaultOption() {
            @Override
            public boolean closeWhenClickOutside() {
                return true;
            }
        };

        String actions[] = new String[]{"Cancel", "Confirm"};
        GlassPanePopup.showPopup(new SimplePopupBorder(staffEmailProcessRequestPanel, "Process Request: Email", actions, (pc, i) -> {
            if (i == 1) {
                List<File> files = staffEmailProcessRequestPanel.getSelectedFileList();
                if (files == null) {
                    notifyWarning("No Selected Files");
                    return;
                }

                DefaultOption confirmOption = new DefaultOption() {
                    @Override
                    public boolean closeWhenClickOutside() {
                        return true;
                    }
                };

                String confirmActions[] = new String[]{"Cancel", "Send"};
                GenericModalPanel confirmPanel = new GenericModalPanel(
                        "Ready to Send?",
                        "Double-check your email and attachments before sending."
                );

                GlassPanePopup.showPopup(new SimplePopupBorder(confirmPanel, "", confirmActions, (confirmPc, confirmIndex) -> {
                    if (confirmIndex == 1) {
                        emailController.sendEmailWithAttachments(
                                requester.getEmail(),
                                "Student Document Request System:",
                                "Documents:",
                                files
                        );
                        requestDAO.updateRequestStatus(7, req.getID());
                        requestDAO.addRequestHistory(req.getID(), 7, "");
                        loadAllRequestSummaryForAdmin();

                        loadGenericModal("Email Sent Successfully", "Your attachments have been delivered.");

                        confirmPc.closePopup();
                        pc.closePopup();
                    } else {
                        confirmPc.closePopup();
                    }
                }));
            } else {
                pc.closePopup();
            }
        }));
    }
    
    private void loadGenericModal(String heading, String subheading){
    GenericModalPanel genericModalPanel = new GenericModalPanel(heading,subheading);
       
       DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Close"};
        GlassPanePopup.showPopup(new SimplePopupBorder(genericModalPanel, "", actions, (pc, i) -> {
                if(i==1){
                    pc.closePopup();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));      
   }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private util.ButtonAction btnOpen;
    private util.ButtonAction btnRefreshList;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jtxtSearch;
    private javax.swing.JPanel pnlTableContainer;
    // End of variables declaration//GEN-END:variables
}
