
package main.view.general.cards;

import main.models.Course;

public class GeneralEditCoursePanel extends javax.swing.JPanel {

    public GeneralEditCoursePanel(Course course) {
        initComponents();
        loadCourse(course);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        txtCurrentCourse = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtNewCourse = new javax.swing.JTextField();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Course name:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 90, 20));
        add(txtCurrentCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 340, 30));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel8.setText("New Course name:");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 120, 20));
        add(txtNewCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 340, 30));
    }// </editor-fold>//GEN-END:initComponents
    
    private void loadCourse(Course course){
        txtCurrentCourse.setText(course.getName());
    }
    
    public Course getUpdatedCourse(){
        Course course = new Course();
        course.setName(txtNewCourse.getText());
        if(course.getName().isEmpty()){
            System.out.println("Course doesnt contain any values!");
        }
        return course;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtCurrentCourse;
    private javax.swing.JTextField txtNewCourse;
    // End of variables declaration//GEN-END:variables
}
