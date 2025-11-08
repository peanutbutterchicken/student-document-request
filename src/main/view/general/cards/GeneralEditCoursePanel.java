
package main.view.general.cards;

import DAO.CourseDAO;
import java.util.List;
import main.models.Course;
import main.models.CourseStatus;

public class GeneralEditCoursePanel extends javax.swing.JPanel {

    public GeneralEditCoursePanel(Course course) {
        initComponents();
        loadCourse(course);
        loadAllCourseStatus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        txtCurrentCourse = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCurrentStatus = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("New Status:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 90, 20));
        add(txtCurrentCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 340, 30));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel5.setText("Course name:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 90, 20));

        txtCurrentStatus.setEditable(false);
        add(txtCurrentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 32, 140, 30));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel6.setText("Course Status:");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 90, 20));

        add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 30, 160, 30));
    }// </editor-fold>//GEN-END:initComponents
    
    private void loadCourse(Course course){
        txtCurrentCourse.setText(course.getName());
        txtCurrentStatus.setText(course.getCourseStatus());
    }
    
    private void loadAllCourseStatus(){
        CourseDAO dao = new CourseDAO();
        List<CourseStatus> stats = dao.getAllCourseStatus();
        
        cmbStatus.removeAllItems();
        for(CourseStatus stat : stats){
            cmbStatus.addItem(stat);
        }
    }
    
    private int getSelectedCourseStatusId(){
        CourseStatus stat = (CourseStatus) cmbStatus.getSelectedItem();
        int selected = stat.getId();
        return selected;
    }
     
    public Course getUpdatedCourse(){
        Course course = new Course();
        course.setName(txtCurrentCourse.getText());
        course.setCourseStatusId(getSelectedCourseStatusId());
        if(course.getName().isEmpty()){
            System.out.println("Course doesnt contain any values!");
        }
        return course;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Object> cmbStatus;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtCurrentCourse;
    private javax.swing.JTextField txtCurrentStatus;
    // End of variables declaration//GEN-END:variables
}
