
package main.view.general;

import DAO.RequestHistoryDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import main.models.RequestHistory;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class GeneralAuditPanel extends javax.swing.JPanel {
    
    private RequestHistoryDAO requestHistoryDAO;
    
    public GeneralAuditPanel() {
        initComponents();
        init();
        loadAllRequestHistory();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        jtxtSearch = new javax.swing.JTextField();
        btnRefreshList = new util.ButtonAction();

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
                "SELECT", "# ", "Request ID", "Changed by", "Changed to", "Changed at"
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

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 790, 440));

        jSeparator1.setAlignmentX(0.0F);
        jSeparator1.setAlignmentY(0.0F);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 47, 830, -1));

        jtxtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtxtSearchKeyReleased(evt);
            }
        });
        jPanel3.add(jtxtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 30));

        btnRefreshList.setBackground(new java.awt.Color(0, 153, 51));
        btnRefreshList.setForeground(new java.awt.Color(255, 255, 255));
        btnRefreshList.setText("Refresh List");
        btnRefreshList.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnRefreshList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshListActionPerformed(evt);
            }
        });
        jPanel3.add(btnRefreshList, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, 110, 30));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 790, 530));
    }// </editor-fold>//GEN-END:initComponents

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
//        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased

    private void btnRefreshListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshListActionPerformed
        loadAllRequestHistory();
    }//GEN-LAST:event_btnRefreshListActionPerformed
    
    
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

    public void loadAllRequestHistory(){
        requestHistoryDAO = new RequestHistoryDAO();
        List<RequestHistory> historyList = requestHistoryDAO.getAllRequestHistory();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(RequestHistory history : historyList){
            Object[] rowData  = new Object[]{
                Boolean.FALSE,
                history.getId(),
                history.getRequestId(),
                history.getChangedByRoleAndName(),
                history.getRequestStatusType(),
                history.getCreatedAt()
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
    private util.ButtonAction btnRefreshList;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jtxtSearch;
    // End of variables declaration//GEN-END:variables
}
