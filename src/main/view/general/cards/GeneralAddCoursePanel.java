
package main.view.general.cards;

import main.models.Course;

public class GeneralAddCoursePanel extends javax.swing.JPanel {

    public GeneralAddCoursePanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        txtNewCourse = new javax.swing.JTextField();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel4.setText("Course name:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 90, 20));
        add(txtNewCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 340, 30));
    }// </editor-fold>//GEN-END:initComponents

    public Course getNewCourse(){
        Course course = new Course();
        course.setName(txtNewCourse.getText());
        if(course.getName().isEmpty()){
            System.out.println("Course doesnt contain any values!");
            return null;
        }
        return course;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtNewCourse;
    // End of variables declaration//GEN-END:variables
}
