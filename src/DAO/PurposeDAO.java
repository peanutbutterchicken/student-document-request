
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Purpose;

public class PurposeDAO {
    
    public List<Purpose> getAllPurpose(){
        List<Purpose> purposes = new ArrayList<>();
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from purpose")
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Purpose purpose = new Purpose();
                purpose.setID(rs.getInt("id"));
                purpose.setType(rs.getString("type"));
                purposes.add(purpose);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return purposes;
    }
}
