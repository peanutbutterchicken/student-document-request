
package DAO;

import Database.ConnectionProvider;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import main.models.Role;


public class RoleDAO {
    public List<Role> getRoles(){
        List<Role> roles = new ArrayList<>();
        Role role;
        String sql = "SELECT * FROM role";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    role = new Role();
                    role.setId(rs.getInt("id"));
                    role.setType(rs.getString("type"));
                    roles.add(role);
                }
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return roles;
    }
}
