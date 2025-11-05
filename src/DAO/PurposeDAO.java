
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
    
    public String getPurposeTypeById(int purposeId) {
        String purposeType = null;
        String sql = "SELECT type FROM purpose WHERE id = ?";

        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, purposeId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    purposeType = rs.getString("type");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return purposeType;
    }
}
