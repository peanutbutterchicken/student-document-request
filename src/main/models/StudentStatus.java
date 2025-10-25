
package main.models;


public class StudentStatus {
    private int ID;
    private String type;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return type;  // this is what will show in the JComboBox
    }
}
