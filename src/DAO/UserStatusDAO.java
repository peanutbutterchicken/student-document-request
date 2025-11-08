
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.UserStatus;

public class UserStatusDAO {
    public List<UserStatus> getAllUserStatusName(){
        List<UserStatus> stats = new ArrayList<>();
        String sql =  "SELECT * from user_status";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                UserStatus stat = new UserStatus();
                stat.setId(rs.getInt("id"));
                stat.setStatusName(rs.getString("status_name"));
                stat.setDescription(rs.getString("description"));
                stats.add(stat);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return stats;
    }
    
    public boolean setUserStatusNameByUserId(int id){
        String sql = "UPDATE user_status_id FROM user WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
    
    public UserStatus getUserStatusByUserId(int id){
        UserStatus current = null;
        String sql = "SELECT "
                + "us.* "
                + "FROM user u "
                + "JOIN user_status us ON u.user_status_id = us.id "
                + "WHERE u.id = ? ";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1, id);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                current = new UserStatus();
                current.setId(rs.getInt("id"));
                current.setStatusName(rs.getString("status_name"));
                current.setDescription(rs.getString("description"));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return current;
    }
}
