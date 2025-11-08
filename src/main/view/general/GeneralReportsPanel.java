
package main.view.general;

import DAO.CourseDAO;
import DAO.PaymentDAO;
import DAO.RequestDAO;
import com.formdev.flatlaf.FlatClientProperties;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.swing.table.DefaultTableModel;
import main.controller.SignUpController;
import main.models.Course;
import main.models.RequestSummary;
import main.view.general.cards.GeneralAddCoursePanel;
import main.view.general.cards.GeneralEditCoursePanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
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
        initPanelRadius();
//        loadRoles();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datePicker = new raven.datetime.component.date.DatePicker();
        datePicker1 = new raven.datetime.component.date.DatePicker();
        pnl5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        pnl4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtToDate = new javax.swing.JFormattedTextField();
        txtFromDate = new javax.swing.JFormattedTextField();
        jLabel6 = new javax.swing.JLabel();
        btnViewReport = new util.ButtonAction();
        jLabel1 = new javax.swing.JLabel();
        pnl1 = new javax.swing.JPanel();
        lblTotalRequests = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lineChartPanel = new main.view.general.cards.LineChartPanel();
        pnl3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblTotalRevenue = new javax.swing.JLabel();
        pnl2 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblCompletedRequests = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        pieChartPanel = new main.view.general.cards.PieChartPanel();

        setBackground(new java.awt.Color(245, 245, 245));
        setPreferredSize(new java.awt.Dimension(830, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnl5.setBackground(new java.awt.Color(255, 255, 255));
        pnl5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane1.setMaximumSize(null);
        jScrollPane1.setMinimumSize(null);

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
        jTable1.setMaximumSize(new java.awt.Dimension(130, 20));
        jTable1.setPreferredSize(new java.awt.Dimension(830, 210));
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(40);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(40);
        }

        pnl5.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 180));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        pnl5.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        add(pnl5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, 810, 180));

        pnl4.setBackground(new java.awt.Color(255, 255, 255));
        pnl4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 153, 51));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("to");
        pnl4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 30, 30));

        txtToDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtToDateActionPerformed(evt);
            }
        });
        pnl4.add(txtToDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, 120, 30));

        txtFromDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFromDateActionPerformed(evt);
            }
        });
        pnl4.add(txtFromDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 120, 30));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 153, 51));
        jLabel6.setText("Date Range");
        pnl4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, 20));

        btnViewReport.setBackground(new java.awt.Color(0, 153, 51));
        btnViewReport.setForeground(new java.awt.Color(255, 255, 255));
        btnViewReport.setText("View Report");
        btnViewReport.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnViewReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewReportActionPerformed(evt);
            }
        });
        pnl4.add(btnViewReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 10, 140, 40));

        add(pnl4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 810, 60));

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 16)); // NOI18N
        jLabel1.setText("Reports Overview");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, -1, -1, 30));

        pnl1.setBackground(new java.awt.Color(255, 255, 255));
        pnl1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTotalRequests.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblTotalRequests.setForeground(new java.awt.Color(0, 153, 51));
        lblTotalRequests.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalRequests.setText("0000");
        pnl1.add(lblTotalRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 160, -1));

        jLabel14.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 153, 51));
        jLabel14.setText("Total Request");
        pnl1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        add(pnl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 160, 100));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel5.add(lineChartPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 470, 160));

        add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 210, 470, 160));

        pnl3.setBackground(new java.awt.Color(255, 255, 255));
        pnl3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 153, 51));
        jLabel11.setText("Total Revenue");
        pnl3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        lblTotalRevenue.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblTotalRevenue.setForeground(new java.awt.Color(0, 153, 51));
        lblTotalRevenue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalRevenue.setText("000, 000.00");
        pnl3.add(lblTotalRevenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 290, -1));

        add(pnl3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 290, 100));

        pnl2.setBackground(new java.awt.Color(255, 255, 255));
        pnl2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 153, 51));
        jLabel10.setText("Completed Request");
        pnl2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        lblCompletedRequests.setFont(new java.awt.Font("Roboto", 1, 36)); // NOI18N
        lblCompletedRequests.setForeground(new java.awt.Color(0, 153, 51));
        lblCompletedRequests.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCompletedRequests.setText("0000");
        pnl2.add(lblCompletedRequests, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 160, -1));

        add(pnl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 160, 100));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel8.add(pieChartPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 160));

        add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 330, 160));
    }// </editor-fold>//GEN-END:initComponents

    
    private void txtToDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtToDateActionPerformed

    }//GEN-LAST:event_txtToDateActionPerformed

    private void txtFromDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFromDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFromDateActionPerformed
    private void updatePieChartData(List<RequestSummary> summaries){
        int verifiedRequest = (int) summaries.stream()
        .filter(rs -> "payment_verified".equalsIgnoreCase(rs.getRequestStatus()))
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
    
    private void updateLineChartData(List<RequestSummary> summaries) {
        Map<Date, Long> requestsPerDay = new TreeMap<>();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); // adjust to DB format

        for (RequestSummary rs : summaries) {
            String createdAtStr = rs.getCreatedAt();
            if (createdAtStr == null) continue;

            try {
                Date createdAt = formatter.parse(createdAtStr);

                // Normalize to date only
                Calendar cal = Calendar.getInstance();
                cal.setTime(createdAt);
                cal.set(Calendar.HOUR_OF_DAY, 0);
                cal.set(Calendar.MINUTE, 0);
                cal.set(Calendar.SECOND, 0);
                cal.set(Calendar.MILLISECOND, 0);
                Date day = cal.getTime();

                requestsPerDay.put(day, requestsPerDay.getOrDefault(day, 0L) + 1);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        List<Date> xData = new ArrayList<>(requestsPerDay.keySet());
        List<Double> yData = new ArrayList<>();
        for (Long count : requestsPerDay.values()) yData.add(count.doubleValue());

        Map<String, Map.Entry<List<Date>, List<Double>>> chartData = new LinkedHashMap<>();
        chartData.put("Requests per Day", new AbstractMap.SimpleEntry<>(xData, yData));

        lineChartPanel.updateData(chartData, "Requests Over Time");
    }
    
    private void initPanelRadius(){
        pnl1.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        pnl2.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
        pnl3.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 12;");
    }
    
    private void btnViewReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewReportActionPerformed
        String from = getFromDate();
        String to = getToDate();

        if (from == null || to == null) {
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Please select a date range.");
            return;
        }

        requestDAO = new RequestDAO();
        List<RequestSummary> summaries = requestDAO.getAllRequestSummaryFiltered(
            from, to);
        
        paymentDAO = new PaymentDAO();
        int totalRevenue = paymentDAO.getTotalRevenueByDateRange(from, to);
        
        
        int totalRequests = summaries.size();
        int completedRequests = (int) summaries.stream()
        .filter(rs -> "Completed".equalsIgnoreCase(rs.getRequestStatus()))
        .count();
        
        populateCountCards(totalRequests, completedRequests, totalRevenue);
        populateTable(summaries);
        updatePieChartData(summaries);
        updateLineChartData(summaries);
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
    
//    private void loadRoles(){
//        RoleDAO roleDAO = new RoleDAO();
//        List<Role> roles = roleDAO.getRoles();
//        
//        cmbRole.removeAllItems();
//        cmbRole.addItem("Select a Role");
//        for(Role role : roles){
//            if ("Student".equalsIgnoreCase(role.getType())) {
//                continue;
//            }
//            cmbRole.addItem(role);
//        }
//        cmbRole.setSelectedIndex(0);
//        
//        cmbUser.removeAllItems();
//        cmbUser.addItem("");
//    }
    
//    private void loadUserByRole(Role role){
//        cmbUser.removeAllItems();
//        cmbUser.addItem("");
//        
//        if(role == null){
//            return;
//        }
//        UserDAO userDAO = new UserDAO();
//        List<User> users = userDAO.getUsersByRoleId(role.getId());
//        
//        cmbUser.removeAllItems();
//        cmbUser.addItem("Select a User");
//        
//        for(User user : users){
//            cmbUser.addItem(user);
//        }
//    }
    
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
    private raven.datetime.component.date.DatePicker datePicker;
    private raven.datetime.component.date.DatePicker datePicker1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblCompletedRequests;
    private javax.swing.JLabel lblTotalRequests;
    private javax.swing.JLabel lblTotalRevenue;
    private main.view.general.cards.LineChartPanel lineChartPanel;
    private main.view.general.cards.PieChartPanel pieChartPanel;
    private javax.swing.JPanel pnl1;
    private javax.swing.JPanel pnl2;
    private javax.swing.JPanel pnl3;
    private javax.swing.JPanel pnl4;
    private javax.swing.JPanel pnl5;
    private javax.swing.JFormattedTextField txtFromDate;
    private javax.swing.JFormattedTextField txtToDate;
    // End of variables declaration//GEN-END:variables
}
