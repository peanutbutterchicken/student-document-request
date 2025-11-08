
package main.models;


public class Course {
    private int ID;
    private String name;
    private int courseStatusId;
    private String courseStatus;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourseStatusId() {
        return courseStatusId;
    }

    public void setCourseStatusId(int courseStatusId) {
        this.courseStatusId = courseStatusId;
    }

    public String getCourseStatus() {
        return courseStatus;
    }

    public void setCourseStatus(String courseStatus) {
        this.courseStatus = courseStatus;
    }
    
   @Override
    public String toString() {
        return name;  // this is what will show in the JComboBox
    }
}
