
package main.view.student;

import main.view.student.cards.StudentPaymentPanel;
import main.view.student.cards.StudentNewRequestPanel;
import main.view.student.cards.StudentViewRequestPanel;
import DAO.DocumentDAO;
import DAO.PaymentDAO;
import DAO.PurposeDAO;
import DAO.RequestDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import static java.awt.Frame.NORMAL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import main.controller.DocumentController;
import main.controller.PaymentController;
import main.controller.RequestController;
import main.models.Document;
import main.models.Payment;
import main.models.Request;
import main.models.RequestSummary;
import main.models.User;
import main.view.student.cards.MarkRequestAsCompleted;
import main.view.student.cards.StudentViewRequestAndPaymentPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class StudentRequestPanel extends javax.swing.JPanel {

    private StudentNewRequestPanel studentNewRequestPanel;
    private StudentPaymentPanel studentPaymentPanel;
    
    private StudentViewRequestPanel studentViewRequestPanel;
    private StudentViewRequestAndPaymentPanel studentViewRequestAndPaymentPanel;
    
    private RequestDAO requestDAO;
    private DocumentDAO documentDAO;
    private PaymentDAO paymentDAO;
    private UserDAO userDAO;
    
    public StudentRequestPanel() {
        initComponents();
        init();
        loadAllRequestSummary();
    }

    /**/
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnRefreshList = new util.ButtonAction();
        jtxtSearch = new javax.swing.JTextField();
        btnView = new util.ButtonAction();
        btnPayNow = new util.ButtonAction();
        btnNewRequest = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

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

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 790, 310));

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
        jPanel3.add(btnRefreshList, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 10, 110, 30));

        jtxtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtxtSearchKeyReleased(evt);
            }
        });
        jPanel3.add(jtxtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 30));

        btnView.setBackground(new java.awt.Color(0, 153, 51));
        btnView.setForeground(new java.awt.Color(255, 255, 255));
        btnView.setText("View");
        btnView.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });
        jPanel3.add(btnView, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, 30));

        btnPayNow.setBackground(new java.awt.Color(0, 153, 51));
        btnPayNow.setForeground(new java.awt.Color(255, 255, 255));
        btnPayNow.setText("Pay Now");
        btnPayNow.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnPayNow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPayNowActionPerformed(evt);
            }
        });
        jPanel3.add(btnPayNow, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 100, 30));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 360));

        btnNewRequest.setBackground(new java.awt.Color(0, 153, 51));
        btnNewRequest.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnNewRequest.setForeground(new java.awt.Color(255, 255, 255));
        btnNewRequest.setText("REQUEST NOW");
        btnNewRequest.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNewRequest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewRequestActionPerformed(evt);
            }
        });
        add(btnNewRequest, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 540, 150, 50));

        jPanel1.setBackground(new java.awt.Color(0, 153, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/stp3.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, 220, 90));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/stp11.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, 220, 90));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/view/resources/stp2.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 30, 220, 90));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 790, 140));
    }// </editor-fold>//GEN-END:initComponents

    private void btnNewRequestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewRequestActionPerformed
        loadNewRequestModal();
    }//GEN-LAST:event_btnNewRequestActionPerformed

    private void btnRefreshListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshListActionPerformed
        loadAllRequestSummary();
    }//GEN-LAST:event_btnRefreshListActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewActionPerformed
        List<Integer> ids = getSelectedRequest();
        
        requestDAO = new RequestDAO();
        documentDAO = new DocumentDAO();
        paymentDAO = new PaymentDAO();
        userDAO = new UserDAO();
        if(!ids.isEmpty()){
            if(ids.size() == 1){
                int id = ids.get(0);
                Request req = requestDAO.getRequestByRequestId(id);
                List<Document> docs = documentDAO.getSelectedDocuments(id);
                Payment payment = paymentDAO.getPaymentByRequestId(id);
                User requester = userDAO.getRequesterDetails(id);
                
                if(req == null){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Request not found");
                    return;
                }
                
                String status = req.getRequestStatus();
                String mode = req.getModeOfDeliveryType();
                System.out.println("DEBUG >> Status: '" + status + "'");
                System.out.println("DEBUG >> Mode: '" + mode + "'");
                
                if(status.equalsIgnoreCase("AWAITING_PAYMENT")){ 
                    loadViewRequestModal(req, requester, docs);
                }
                else if(status.equalsIgnoreCase("PAYMENT_SUBMITTED") || 
                        status.equalsIgnoreCase("PAYMENT_VERIFIED") ||
                        status.equalsIgnoreCase("PAYMENT_REJECTED") || 
                        status.equalsIgnoreCase("PROCESSING_DOCUMENT") || 
                        status.equalsIgnoreCase("COMPLETED")){
                    loadViewRequestAndPaymentModal(req, requester, docs, payment);
                }
                else if(status.equalsIgnoreCase("RELEASED")){
                    loadMarkRequestAsCompleteModal(id);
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
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select a request to view");
        }
    }//GEN-LAST:event_btnViewActionPerformed

    private void btnPayNowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayNowActionPerformed
        List<Integer> ids = getSelectedRequest();
        
        requestDAO = new RequestDAO();
        documentDAO = new DocumentDAO();
        paymentDAO = new PaymentDAO();
        userDAO = new UserDAO();
        
        if(!ids.isEmpty()){
            if(ids.size() == 1){
                int id = ids.get(0);
                Request req = requestDAO.getRequestByRequestId(id);
                List<Document> docs = documentDAO.getSelectedDocuments(id);
                Payment payment = paymentDAO.getPaymentByRequestId(id);
                
                if(req == null){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Request not found");
                    return;
                }
                
                String status = req.getRequestStatus();
                System.out.println("DEBUG >> Status: '" + status + "'");
                
                if(status.equalsIgnoreCase("AWAITING_PAYMENT")){ 
                    loadPaymentModal(id, req, docs, payment);
                }
                else if(status.equalsIgnoreCase("PAYMENT_SUBMITTED") || 
                        status.equalsIgnoreCase("PAYMENT_VERIFIED") ||
                        status.equalsIgnoreCase("PAYMENT_REJECTED") || 
                        status.equalsIgnoreCase("PROCESSING_DOCUMENT")){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "Request already paid!");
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
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select a request to pay");
        }
    }//GEN-LAST:event_btnPayNowActionPerformed

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased
    
    private void loadMarkRequestAsCompleteModal(int id){
        MarkRequestAsCompleted markRequestAsCompleted = new MarkRequestAsCompleted();
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        
        String actions[] = new String[] {"Not Now", "Finish"};
        GlassPanePopup.showPopup(new SimplePopupBorder(markRequestAsCompleted, "Confirm Completion", actions, (pc, i) -> {
            if(i ==1){
                    if("COMPLETED".equals(markRequestAsCompleted.getSelectedAction())){
                        requestDAO.updateRequestStatus(8, id); // 5 = processing_document
                        requestDAO.addRequestHistory(id, 8, "");
                        loadAllRequestSummary();
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Confirmation Success!");
                    }
                    GlassPanePopup.closePopupAll();
            }
            else {
                pc.closePopup();
            }
        }));
    }
    
    private void loadPaymentModal(int selectedRequestId, Request req, List<Document> docs, Payment payment){
        studentPaymentPanel = new StudentPaymentPanel();
        DocumentController documentController = new DocumentController();
        PurposeDAO purDAO = new PurposeDAO();
         
        // set selected docs from the new request modal
        studentPaymentPanel.setTxtDocRequested(docs);
        studentPaymentPanel.setTxtPurpose(req.getPurposeType());
        studentPaymentPanel.setTxtTotalFee(String.valueOf(documentController.getDocumentTotalFee(docs)));
        
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        
            String actions[] = new String[] {"Not Now", "Confirm"};
        GlassPanePopup.showPopup(new SimplePopupBorder(studentPaymentPanel, "Payment required", actions, (pc, i) -> {
            if(i ==1){
                if(studentPaymentPanel.validatePaymentFields()){
                    createPayment(selectedRequestId);
                    Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Payment Completed!");
                    GlassPanePopup.closePopupAll();
                    loadAllRequestSummary();
                }
                else{
                    Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Please complete all payment details.");
                }
            }
            else {
                pc.closePopup();
            }
        }));
    
    }
    private void loadViewRequestAndPaymentModal(Request req, User requester, List<Document> docs, Payment payment){
        studentViewRequestAndPaymentPanel = new StudentViewRequestAndPaymentPanel(req, requester, docs, payment);
        studentViewRequestAndPaymentPanel.setTxtDocRequested(docs);
        
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Close"};
        GlassPanePopup.showPopup(new SimplePopupBorder(studentViewRequestAndPaymentPanel, "View Request", actions, (pc, i) -> {
                if(i==1){
                    
                }
                else{
                    pc.closePopup();
                }
            } 
        )); 
    }
    
    private void loadViewRequestModal(Request req, User requester, List<Document> docs){
        studentViewRequestPanel = new StudentViewRequestPanel(req, requester, docs);
        studentViewRequestPanel.setTxtDocRequested(docs);
         
       DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Close"};
        GlassPanePopup.showPopup(new SimplePopupBorder(studentViewRequestPanel, "View Request", actions, (pc, i) -> {
                if(i==1){
                    
                }
                else{
                    pc.closePopup();
                }
            } 
        )); 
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
   
    private void loadPaymentModalOfLatestRequest(){
        studentPaymentPanel = new StudentPaymentPanel();
        DocumentController documentController = new DocumentController();    
        RequestDAO reqDAO = new RequestDAO();
        DocumentDAO docDAO = new DocumentDAO();
        PurposeDAO purDAO = new PurposeDAO();
        
        Request latestRequest = reqDAO.getLatestRequest();
        List<Document> selectedDocuments = docDAO.getSelectedDocuments(latestRequest.getID());
        
        // set selected docs from the new request modal
        studentPaymentPanel.setTxtDocRequested(selectedDocuments);
        studentPaymentPanel.setTxtPurpose(purDAO.getPurposeTypeById(latestRequest.getPurposeID()));
        studentPaymentPanel.setTxtTotalFee(String.valueOf(documentController.getDocumentTotalFee(selectedDocuments)));
        
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        
        String actions[] = new String[] {"Not Now", "Submit"};
        GlassPanePopup.showPopup(new SimplePopupBorder(studentPaymentPanel, "Payment required", actions, (pc, i) -> {
            if(i ==1){
                if(studentPaymentPanel.validatePaymentFields()){
                    createPayment(latestRequest.getID());
                    Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Payment Completed!");
                    GlassPanePopup.closePopupAll();
                    loadAllRequestSummary();
                }
                else{
                    Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Please complete all payment details.");
                }
            }
            else {
                pc.closePopup();
            }
        }));
    }
    
    private void loadNewRequestModal(){
        studentNewRequestPanel = new StudentNewRequestPanel();
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Submit Request"};
        GlassPanePopup.showPopup(new SimplePopupBorder(studentNewRequestPanel, "New Request", actions, (pc, i) -> {
                if(i==1){
                    String validatorResult = studentNewRequestPanel.validateContactAndId();
                    if(studentNewRequestPanel.validateNewRequestFields() && validatorResult.equalsIgnoreCase("valid")) {
                        createNewRequest();
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Request Submitted Successfully!");
                        pc.closePopup();
                        
                        loadPaymentModalOfLatestRequest();
                        loadAllRequestSummary();
                    }
                    else if(!validatorResult.equalsIgnoreCase("valid")){
                        JOptionPane.showMessageDialog(null, validatorResult, "PDM-SDRS", JOptionPane.WARNING_MESSAGE);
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
    
    private void createNewRequest(){
        String defaultRemarks = "";
        RequestController requestController = new RequestController();
        requestController.createRequest( 
            studentNewRequestPanel.getSelectedCourseID(),
            studentNewRequestPanel.getTxtStudentNo(),
            studentNewRequestPanel.getTxtBdate(),
            studentNewRequestPanel.getTxtBplace(),
            studentNewRequestPanel.getTxtLastSemAttended(),
            studentNewRequestPanel.getTxtPresentHomeAddress(),
            studentNewRequestPanel.getTxtSchLastAttended(),
            studentNewRequestPanel.getTxtAddOfSchLastAttended1(),
            studentNewRequestPanel.getSelectedStudentStatusID(),
            studentNewRequestPanel.getSelectedPurposeID(),
            studentNewRequestPanel.getSelectedModeOfDeliveryID(),
            defaultRemarks,
            studentNewRequestPanel.getTxtContactNo(),
            studentNewRequestPanel.getSelectedDocuments()
            );
    }
    
    private void createPayment(int reqId){
        PaymentController paymentController = new PaymentController();
        Payment payment = new Payment();
        payment.setReferenceNo(studentPaymentPanel.getReferenceNo());
        payment.setAmount(studentPaymentPanel.getAmountPaid());
        
        paymentController.createPayment(payment, reqId);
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
        
        // button designs
        FlatSVGIcon arrowIcon = new FlatSVGIcon("main/view/resources/icons/chevron.svg");
        arrowIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> Color.WHITE));
        btnNewRequest.setIcon(arrowIcon);
        btnNewRequest.setHorizontalTextPosition(SwingConstants.LEFT);
    }
    
    public void loadAllRequestSummary(){
        requestDAO = new RequestDAO();
        List<RequestSummary> summaries = requestDAO.getAllRequestSummary();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnNewRequest;
    private util.ButtonAction btnPayNow;
    private util.ButtonAction btnRefreshList;
    private util.ButtonAction btnView;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jtxtSearch;
    // End of variables declaration//GEN-END:variables
}
