
package main.view.general;

import DAO.CourseDAO;
import DAO.PaymentDAO;
import DAO.RequestDAO;
import DAO.RoleDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.DefaultTableModel;
import main.controller.SignUpController;
import main.models.Course;
import main.models.Request;
import main.models.RequestSummary;
import main.models.Role;
import main.models.User;
import main.view.general.cards.GeneralAddCoursePanel;
import main.view.general.cards.GeneralEditCoursePanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class GeneralReportsPanel extends javax.swing.JPanel {

    private GeneralAddCoursePanel generalAddCoursePanel;
    private GeneralEditCoursePanel generalEditCoursePanel;
    
    private CourseDAO courseDAO;
    private RequestDAO requestDAO;
    private PaymentDAO paymentDAO;
    
    public GeneralReportsPanel() {
        initComponents();
        init();
        initDatePicker();
        loadRoles();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datePicker = new raven.datetime.component.date.DatePicker();
        datePicker1 = new raven.datetime.component.date.DatePicker();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtToDate = new javax.swing.JFormattedTextField();
        jLabel4 = new javax.swing.JLabel();
        txtFromDate = new javax.swing.JFormattedTextField();
        cmbUser = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        btnViewReport = new util.ButtonAction();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblTotalRequests = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblTotalRevenue = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblCompletedRequests = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        pieChartPanel = new main.view.general.cards.PieChartPanel();
        jPanel10 = new javax.swing.JPanel();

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
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "#", "Student No", "Course", "Documents Requested", "Mode", "Date Requested", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(40);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(40);
        }

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 150));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, 810, 150));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 153, 51));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("to");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 30, 30));

        txtToDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtToDateActionPerformed(evt);
            }
        });
        jPanel1.add(txtToDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, 120, 30));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 153, 51));
        jLabel4.setText("User");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, -5, -1, 30));

        txtFromDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFromDateActionPerformed(evt);
            }
        });
        jPanel1.add(txtFromDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 120, 30));

        jPanel1.add(cmbUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 20, 120, 30));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 153, 51));
        jLabel6.setText("Date Range");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, 20));

        cmbRole.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRoleActionPerformed(evt);
            }
        });
        jPanel1.add(cmbRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 20, 120, 30));

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 153, 51));
        jLabel7.setText("Role");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, -5, -1, 30));

        btnViewReport.setBackground(new java.awt.Color(0, 153, 51));
        btnViewReport.setForeground(new java.awt.Color(255, 255, 255));
        btnViewReport.setText("View Report");
        btnViewReport.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnViewReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewReportActionPerformed(evt);
            }
        });
        jPanel1.add(btnViewReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 10, 140, 40));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 810, 60));

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 16)); // NOI18N
        jLabel1.setText("Reports Overview");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, -1, -1, 30));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTotalRequests.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblTotalRequests.setForeground(new java.awt.Color(0, 153, 51));
        lblTotalRequests.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalRequests.setText("0000");
        jPanel4.add(lblTotalRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 160, -1));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 153, 51));
        jLabel14.setText("Total Request");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 160, 100));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 153, 51));
        jLabel13.setText("Revenue by month");
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 210, 470, 160));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 153, 51));
        jLabel11.setText("Total Revenue");
        jPanel6.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        lblTotalRevenue.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblTotalRevenue.setForeground(new java.awt.Color(0, 153, 51));
        lblTotalRevenue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalRevenue.setText("000, 000.00");
        jPanel6.add(lblTotalRevenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 290, -1));

        add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 290, 100));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 153, 51));
        jLabel10.setText("Completed Request");
        jPanel7.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        lblCompletedRequests.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblCompletedRequests.setForeground(new java.awt.Color(0, 153, 51));
        lblCompletedRequests.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCompletedRequests.setText("0000");
        jPanel7.add(lblCompletedRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 160, -1));

        add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 160, 100));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel8.add(pieChartPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 160));

        add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 330, 160));

        jPanel10.setBackground(new java.awt.Color(0, 153, 51));
        add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 540, 150, 50));
    }// </editor-fold>//GEN-END:initComponents

    
    private void txtToDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtToDateActionPerformed

    }//GEN-LAST:event_txtToDateActionPerformed

    private void txtFromDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFromDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFromDateActionPerformed

    private void cmbRoleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRoleActionPerformed
        Object selected = cmbRole.getSelectedItem();

        if(selected instanceof Role) {
            loadUserByRole((Role) selected);
        }
        else {
            loadUserByRole(null);
        }
    }//GEN-LAST:event_cmbRoleActionPerformed
    private void updatePieChartData(List<RequestSummary> summaries){
        int verifiedRequest = (int) summaries.stream()
        .filter(rs -> "verified_request".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        int processingRequest = (int) summaries.stream()
        .filter(rs -> "processing_document".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        int releasedRequest = (int) summaries.stream()
        .filter(rs -> "released".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        int completedRequest = (int) summaries.stream()
        .filter(rs -> "completed".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        
        Map<String, Integer> newData = new LinkedHashMap<>();
        newData.put("Verified", verifiedRequest);
        newData.put("Processing", processingRequest);
        newData.put("Released", releasedRequest);
        newData.put("Completed", completedRequest);

        pieChartPanel.updateData(newData, "Request by Status");
    
    }
    private void btnViewReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewReportActionPerformed
        String from = getFromDate();
        String to = getToDate();

        Role selectedRole = (cmbRole.getSelectedItem() instanceof Role) ? (Role) cmbRole.getSelectedItem() : null;
        User selectedUser = (cmbUser.getSelectedItem() instanceof User) ? (User) cmbUser.getSelectedItem() : null;
        System.out.println(selectedRole + " " + selectedUser);
        if (from == null || to == null) {
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Please select a date range.");
            return;
        }

        requestDAO = new RequestDAO();
        List<RequestSummary> summaries = requestDAO.getAllRequestSummaryFiltered(
            from, to,
            selectedRole != null ? selectedRole.getId() : null,
            selectedUser != null ? selectedUser.getId() : null
        );
        
        paymentDAO = new PaymentDAO();
        int totalRevenue = paymentDAO.getTotalRevenueByDateRange(from, to);
        
        
        int totalRequests = summaries.size();
        int completedRequests = (int) summaries.stream()
        .filter(rs -> "Completed".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        populateCountCards(totalRequests, completedRequests, totalRevenue);
        populateTable(summaries);
        updatePieChartData(summaries);
    }//GEN-LAST:event_btnViewReportActionPerformed
    
    private void populateCountCards(int totalRequests, int completedRequests, int totalRevenue){
        // request
        lblTotalRequests.setText(String.valueOf(totalRequests));
        lblCompletedRequests.setText(String.valueOf(completedRequests));
        
        // payments
        DecimalFormat df = new DecimalFormat("#,##0.00");
        String formatted = "₱ " + df.format(totalRevenue);
        lblTotalRevenue.setText(formatted);
    }
    
    private void populateTable(List<RequestSummary> summaries){
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(RequestSummary rs : summaries){
            Object[] rowData  = new Object[]{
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
    
    private void initDatePicker(){
        datePicker.setCloseAfterSelected(true);
        datePicker.setEditor(txtFromDate);
        
        datePicker1.setCloseAfterSelected(true);
        datePicker1.setEditor(txtToDate);
    }
    
    private void loadRoles(){
        RoleDAO roleDAO = new RoleDAO();
        List<Role> roles = roleDAO.getRoles();
        
        cmbRole.removeAllItems();
        cmbRole.addItem("Select a Role");
        for(Role role : roles){
            if ("Student".equalsIgnoreCase(role.getType())) {
                continue;
            }
            cmbRole.addItem(role);
        }
        cmbRole.setSelectedIndex(0);
        
        cmbUser.removeAllItems();
        cmbUser.addItem("");
    }
    
    private void loadUserByRole(Role role){
        cmbUser.removeAllItems();
        cmbUser.addItem("");
        
        if(role == null){
            return;
        }
        UserDAO userDAO = new UserDAO();
        List<User> users = userDAO.getUsersByRoleId(role.getId());
        
        cmbUser.removeAllItems();
        cmbUser.addItem("Select a User");
        
        for(User user : users){
            cmbUser.addItem(user);
        }
    }
    
    private void loadAddCoursePanel(){
        courseDAO = new CourseDAO();
        SignUpController controller = new SignUpController();
        
        generalAddCoursePanel = new GeneralAddCoursePanel();
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Add"};
        GlassPanePopup.showPopup(new SimplePopupBorder(generalAddCoursePanel, "Add new course", actions, (pc, i) -> {
            if(i==1){
                Course course = new Course();
                course.setName(generalAddCoursePanel.getNewCourse().getName());

                if(courseDAO.addCourse(course)){
                    Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Course added Successfully!");
                }
                else{
                    Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Failed adding course");
                }
                pc.closePopup();
                loadAllCourse();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private void loadEditCoursePanel(int id, Course course, CourseDAO dao){
        generalEditCoursePanel = new GeneralEditCoursePanel(course);
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Confirm Edit"};
        GlassPanePopup.showPopup(new SimplePopupBorder(generalEditCoursePanel, "Edit course", actions, (pc, i) -> {
                if(i==1){
                    if(dao.updateCourseById(generalEditCoursePanel.getUpdatedCourse(), id)){
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "User Edit Success!");
                    }
                    else{
                        Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "User Edit Failed!");
                    }
                    loadAllCourse();
                    pc.closePopup();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private List<Integer> getSelectedCourseId(){
        List<Integer> ids = new ArrayList<>();
        for(int i = 0 ; i < jTable1.getRowCount(); i++){
            if((boolean)jTable1.getValueAt(i, 0)){
               int id = (int) jTable1.getValueAt(i, 1);
               ids.add(id);
            }
        }
        return ids;
    }
    
    public void loadAllCourse(){
        courseDAO = new CourseDAO();
        List<Course> courses = courseDAO.getAllCourse();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(Course course : courses){
            Object[] rowData  = new Object[]{
                Boolean.FALSE,
                course.getID(),
                course.getName(),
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
        
        jTable1.getTableHeader().setDefaultRenderer(new TableHeaderAlignment(jTable1));
        
    }
    
    public String getFromDate() {
        return datePicker.getSelectedDate() != null 
            ? datePicker.getSelectedDate().toString()  // returns yyyy-MM-dd
            : null;
    }

    public String getToDate() {
        return datePicker1.getSelectedDate() != null 
            ? datePicker1.getSelectedDate().toString()
            : null;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private util.ButtonAction btnViewReport;
    private javax.swing.JComboBox<Object> cmbRole;
    private javax.swing.JComboBox<Object> cmbUser;
    private raven.datetime.component.date.DatePicker datePicker;
    private raven.datetime.component.date.DatePicker datePicker1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblCompletedRequests;
    private javax.swing.JLabel lblTotalRequests;
    private javax.swing.JLabel lblTotalRevenue;
    private main.view.general.cards.PieChartPanel pieChartPanel;
    private javax.swing.JFormattedTextField txtFromDate;
    private javax.swing.JFormattedTextField txtToDate;
    // End of variables declaration//GEN-END:variables
}
