
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.ModeOfDelivery;


public class ModeOfDeliveryDAO {
    
    public List<ModeOfDelivery> getAllModeOfDelivery(){
        List<ModeOfDelivery> modeOfDeliveries = new ArrayList<>();
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from mode_of_delivery")
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                ModeOfDelivery modes = new ModeOfDelivery();
                modes.setID(rs.getInt("id"));
                modes.setType(rs.getString("type"));
                modeOfDeliveries.add(modes);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return modeOfDeliveries;
    }
}

