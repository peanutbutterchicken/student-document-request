
package main.models;


public class Course {
    private int ID;
    private String name;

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
    
   @Override
    public String toString() {
        return name;  // this is what will show in the JComboBox
    }
}
