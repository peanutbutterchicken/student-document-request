
package DAO;

import Database.ConnectionProvider;
import main.models.User;
import java.sql.*;

/**
 *
 * @author markj
 */
public class UserDAO {
    
    public boolean isExistingEmail(String email){ // verifier
        // database query checks if email existed for user
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from user where email = ?")
        ){
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // returns true if email is found in the database.   
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    };
    
    
    public void registerUser(User currentUser){ // sign up
        if(!isExistingEmail(currentUser.getEmail())){
            // sends user info to the db registering the user. Succesfully registering the user
            try(
                Connection conn = ConnectionProvider.createConnection();
                PreparedStatement stmt = conn.prepareStatement("insert into user(role_id, firstname, lastname, middlename, email, password_hash) values(?, ?, ?, ?, ?, ?)")
            ) {
                stmt.setInt(1, currentUser.getRoleId());
                stmt.setString(2, currentUser.getFirstname());
                stmt.setString(3, currentUser.getLastname());
                stmt.setString(4, currentUser.getMiddlename());
                stmt.setString(5, currentUser.getEmail());
                stmt.setString(6, currentUser.getPasswordHash());
                stmt.executeUpdate();

            }
            catch (SQLException e){
                e.printStackTrace();
            }
        }
    }
    
    public User LoginUser(User user){
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select id, role_id, firstname, lastname, middlename from user where email = ?")
        )  {
            stmt.setString(1, user.getEmail());
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                user.setId(rs.getInt("id"));
                user.setRoleId(rs.getInt("role_id"));
                user.setFirstname(rs.getString("firstname"));
                user.setLastname(rs.getString("lastname"));
                user.setMiddlename(rs.getString("middlename"));
                return user;
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    
    public String getDBPasswordHash(String email){
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select password_hash from user where email = ?")
        ){
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            // returns true if email and password match in the database.
            while(rs.next()){
                String dbHashedPassword = rs.getString("password_hash");
                return dbHashedPassword;
            } 
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
