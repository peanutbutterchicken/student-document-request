
package main.view.admin;

import DAO.RequestDAO;
import DAO.UserDAO;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import static java.awt.Frame.NORMAL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import main.controller.SignUpController;
import main.models.User;
import main.view.admin.cards.AdminAddUserPanel;
import main.view.admin.cards.AdminEditUserPanel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import util.CheckBoxTableHeaderRenderer;
import util.TableHeaderAlignment;


public class AdminUserManagementPanel extends javax.swing.JPanel {

    private AdminAddUserPanel adminAddUserPanel;
    private AdminEditUserPanel adminEditUserPanel;
    
    private UserDAO userDAO;
    private RequestDAO requestDAO;
    
    public AdminUserManagementPanel() {
        initComponents();
        init();
        loadAllUser();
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
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "SELECT", "# ", "Role", "Firstname", "Lastname", "Middlename", "Email", "Status"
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
            jTable1.getColumnModel().getColumn(2).setMinWidth(100);
            jTable1.getColumnModel().getColumn(2).setMaxWidth(100);
            jTable1.getColumnModel().getColumn(6).setMinWidth(200);
            jTable1.getColumnModel().getColumn(6).setMaxWidth(200);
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
        loadAddUserPanel();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        List<Integer> ids = getSelectedUserId();
        userDAO = new UserDAO();
        if(!ids.isEmpty()){
            if(ids.size() == 1){
                int id = ids.get(0);
                User user = userDAO.getUserById(id);
                
                System.out.println(user.getFirstname()  + user.getLastname() + user.getMiddlename() + user.getRolename());
                if(user == null){
                    Notifications.getInstance().show(Notifications.Type.WARNING, "User not found");
                    return;
                }
                else {                      
                    loadEditUserPanel(id, user, userDAO);
                }
            }
            else{
                Notifications.getInstance().show(Notifications.Type.WARNING, "Please select only one user");
            }
        }
        else{
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select a user to edit");
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void jtxtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtxtSearchKeyReleased
        search(jtxtSearch.getText().trim());
    }//GEN-LAST:event_jtxtSearchKeyReleased
    
    private void loadAddUserPanel(){
        userDAO = new UserDAO();
        SignUpController controller = new SignUpController();
        
        adminAddUserPanel = new AdminAddUserPanel();
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Add"};
        GlassPanePopup.showPopup(new SimplePopupBorder(adminAddUserPanel, "Add new user", actions, (pc, i) -> {
                if(i==1){
                    int roleId = adminAddUserPanel.getSelectedRoleId();
                    String fname = adminAddUserPanel.getTxtFName();
                    String lname = adminAddUserPanel.getTxtLName();
                    String mname = adminAddUserPanel.getTxtMName();
                    String email = adminAddUserPanel.getTxtEmail();
                    String pw = adminAddUserPanel.getTxtPW();
                    
                    
                    switch(adminAddUserPanel.validateFields(fname, lname, mname, email, pw)){
                        case "EMPTY_FIELDS":
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Empty Fields");
                            break;
                        case "INVALID_NAME":
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Invalid Name");
                            break;
                        case "INVALID_PASSWORD":
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Invalid Password");
                            break;
                            
                        case "INVALID_EMAIL":
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Invalid Email");
                            break;
                            
                        case "EMAIL_EXIST":
                            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Email already used!");
                            break;
                            
                        case "VALID":
                            User user = new User();
                                user.setRoleId(roleId);
                                user.setFirstname(fname);
                                user.setLastname(lname);
                                user.setMiddlename(mname);
                                user.setEmail(email);
                                user.setPasswordHash(controller.HashPassword(pw));
                                user.setStatusId(3); // 3 = "To_Change_Password" for users added by the admin to change their password on first login.
                            
                            if(userDAO.addUser(user)){
                                Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "User added Successfully!");
                            }
                            else{
                                Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Failed adding user");
                            }
                            pc.closePopup();
                            loadAllUser();
                            break;
                    }
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private void loadEditUserPanel(int id, User user, UserDAO dao){
        adminEditUserPanel = new AdminEditUserPanel(user);
        DefaultOption option = new DefaultOption(){
            @Override
            public boolean closeWhenClickOutside(){
                return true;
            }
        };
        String actions[] = new String[]{"Cancel", "Confirm Edit"};
        GlassPanePopup.showPopup(new SimplePopupBorder(adminEditUserPanel, "Edit user", actions, (pc, i) -> {
                if(i==1){
                    if(dao.updateUserById(id, adminEditUserPanel.getUpdatedUser())){
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "User Edit Success!");
                    }
                    else{
                        Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "User Edit Failed!");
                    }
                    loadAllUser();
                    pc.closePopup();
                }
                else{
                    pc.closePopup();
                }
            } 
        ));  
    }
    
    private List<Integer> getSelectedUserId(){
        List<Integer> ids = new ArrayList<>();
        for(int i = 0 ; i < jTable1.getRowCount(); i++){
            if((boolean)jTable1.getValueAt(i, 0)){
               int id = (int) jTable1.getValueAt(i, 1);
               ids.add(id);
            }
        }
        return ids;
    }
    
    private void search(String search){
        try{
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            if(jTable1.isEditing()){
                jTable1.getCellEditor().stopCellEditing();
            }
            model.setRowCount(0);
            List<User> users = userDAO.search(search);
            for (User user : users){
                Object[] rowData = new Object[]{
                    Boolean.FALSE,
                    user.getId(),
                    user.getRolename(),
                    user.getFirstname(),
                    user.getLastname(),
                    user.getMiddlename(),
                    user.getEmail(),
                    user.getStatus()
                };
                model.addRow(rowData);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    

    public void loadAllUser(){
        userDAO = new UserDAO();
        List<User> users = userDAO.getUsers();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for(User user : users){
            Object[] rowData  = new Object[]{
                Boolean.FALSE,
                user.getId(),
                user.getRolename(),
                user.getFirstname(),
                user.getLastname(),
                user.getMiddlename(),
                user.getEmail(),
                user.getStatus()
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
