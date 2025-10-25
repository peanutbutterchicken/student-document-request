
package main.models;


public class ModeOfDelivery {
    private int ID;
    private String Type;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }
    
    @Override
    public String toString() {
        return Type;  // this is what will show in the JComboBox
    }
}
