
package DAO;

import Database.ConnectionProvider;
import main.models.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
        
        String sql = "SELECT "
                + "u.id, "
                + "u.role_id, "
                + "r.type AS role_type, "
                + "u.firstname, "
                + "u.lastname, "
                + "u.middlename, "
                + "us.status_name AS status_name "
                + "FROM user u "
                + "JOIN role r ON u.role_id = r.id "
                + "JOIN user_status us ON u.user_status_id = us.id "
                + "WHERE u.email = ?";
        // "select id, role_id, firstname, lastname, middlename from user where email = ?"
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        )  {
            stmt.setString(1, user.getEmail());
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                user.setId(rs.getInt("id"));
                user.setRoleId(rs.getInt("role_id"));
                user.setRolename(rs.getString("role_type"));
                user.setFirstname(rs.getString("firstname"));
                user.setLastname(rs.getString("lastname"));
                user.setMiddlename(rs.getString("middlename"));
                user.setStatus(rs.getString("status_name"));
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
    
    public User getRequesterDetails(int requestId){
        User requester = null;
        
        String sql = "SELECT u.* "
                + "FROM user u "
                + "JOIN request r ON r.user_id = u.id "
                + "WHERE r.id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, requestId);
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    requester = new User();
                    requester.setFirstname(rs.getString("firstname"));
                    requester.setMiddlename(rs.getString("middlename"));
                    requester.setLastname(rs.getString("lastname"));
                    requester.setEmail(rs.getString("email"));
                }
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return requester;
    }
    
    public List<User> getUsers(){
        List<User> users  = new ArrayList<>();
        String sql = "SELECT "
                + "u.id, "
                + "r.type AS role_type, "
                + "u.firstname, "
                + "u.lastname, "
                + "u.middlename, "
                + "u.email, "
                + "us.status_name AS status_name "
                + "FROM user u "
                + "JOIN role r ON u.role_id = r.id "
                + "JOIN user_status us ON u.user_status_id = us.id "
                + "ORDER BY u.role_id ASC";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setRolename(rs.getString("role_type"));
                    user.setFirstname(rs.getString("firstname"));
                    user.setLastname(rs.getString("lastname"));
                    user.setMiddlename(rs.getString("middlename"));
                    user.setEmail(rs.getString("email"));
                    user.setStatus(rs.getString("status_name"));
                    users.add(user);
                }
            }
            
        } catch(SQLException e){
            e.printStackTrace();
        }
        return users;
    }
    
    public List<User> search(String search){
        List<User> users = new ArrayList<>();
        User user;
        String sql = "SELECT "
                + "u.id, "
                + "r.type AS role_type, "
                + "u.firstname, "
                + "u.lastname, "
                + "u.middlename, "
                + "u.email, "
                + "us.status_name AS status_name "
                + "FROM user u "
                + "JOIN role r ON u.role_id = r.id "
                + "JOIN user_status us ON u.user_status_id = us.id "
                + "WHERE u.id LIKE ? "
                + "OR r.type LIKE ? "
                + "OR u.firstname LIKE ? "
                + "OR u.lastname LIKE ? "
                + "OR u.middlename LIKE ? "
                + "OR u.email LIKE ? "
                + "OR us.status_name LIKE ? "
                + "ORDER BY u.role_id ASC";
        
        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            String pattern = "%" + search + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);
            stmt.setString(5, pattern);
            stmt.setString(6, pattern);
            stmt.setString(7, pattern);
            
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setRolename(rs.getString("role_type"));
                    user.setFirstname(rs.getString("firstname"));
                    user.setLastname(rs.getString("lastname"));
                    user.setMiddlename(rs.getString("middlename"));
                    user.setEmail(rs.getString("email"));
                    user.setStatus(rs.getString("status_name"));
                    users.add(user);
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return users;
    }
    
    public User getUserById(int userId){
        User user = null;
        String sql = "SELECT "
                + "r.type AS role_type, "
                + "u.id, "
                + "u.firstname, "
                + "u.lastname, "
                + "u.middlename, "
                + "u.email, "
                + "us.status_name AS status_name "
                + "FROM user u "
                + "JOIN role r ON u.role_id = r.id "
                + "JOIN user_status us ON u.user_status_id = us.id "
                + "WHERE u.id = ? ";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, userId);
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    user = new User();
                    user.setRolename(rs.getString("role_type"));
                    user.setId(rs.getInt("id"));
                    user.setFirstname(rs.getString("firstname"));
                    user.setLastname(rs.getString("lastname"));
                    user.setMiddlename(rs.getString("middlename"));
                    user.setEmail(rs.getString("email"));
                    user.setStatus(rs.getString("status_name"));
                }
            }
            } catch(SQLException e){
                e.printStackTrace();
        }
        return user;
    }
    
    public List<User> getUsersByRoleId(int id){
        List<User> users = new ArrayList<>();
        User user = null;
        String sql = "SELECT "
                + "r.type AS role_type, "
                + "u.firstname, "
                + "u.lastname, "
                + "u.middlename, "
                + "u.email "
                + "FROM user u "
                + "JOIN role r ON u.role_id = r.id "
                + "WHERE r.id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, id);
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    user = new User();
                    user.setRolename(rs.getString("role_type"));
                    user.setFirstname(rs.getString("firstname"));
                    user.setLastname(rs.getString("lastname"));
                    user.setMiddlename(rs.getString("middlename"));
                    user.setEmail(rs.getString("email"));
                    users.add(user);
                }
            }
            } catch(SQLException e){
                e.printStackTrace();
        }
        return users;
    }
    
    public boolean addUser(User user){
        String sql = "INSERT INTO user(role_id, firstname, lastname, middlename, email, password_hash, user_status_id) VALUES(?, ?, ?, ?, ?, ?, ?)";
        if(!isExistingEmail(user.getEmail())){
            try(
                Connection conn = ConnectionProvider.createConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
                stmt.setInt(1, user.getRoleId());
                stmt.setString(2, user.getFirstname());
                stmt.setString(3, user.getLastname());
                stmt.setString(4, user.getMiddlename());
                stmt.setString(5, user.getEmail());
                stmt.setString(6, user.getPasswordHash());
                stmt.setInt(7, user.getStatusId());
                stmt.executeUpdate();

            } catch(SQLException e){
                e.printStackTrace();
            }
            return true;
        }
        return false;
    }
    
    public boolean updateUserById(int userId, User user){
        String sql = "UPDATE user SET role_id = ?, firstname = ?, lastname = ?, middlename = ?, email = ?, user_status_id = ? WHERE id = ?";
            try(
                Connection conn = ConnectionProvider.createConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
                stmt.setInt(1, user.getRoleId());
                stmt.setString(2, user.getFirstname());
                stmt.setString(3, user.getLastname());
                stmt.setString(4, user.getMiddlename());
                stmt.setString(5, user.getEmail());
                stmt.setInt(6, user.getStatusId());
                stmt.setInt(7, userId); 
                int rowsAffected = stmt.executeUpdate();
                return rowsAffected > 0;

            } catch(SQLException e){
                e.printStackTrace();
        }
        return false;
    }
    
    public boolean deleteUserByIds(List<Integer> ids){
        String appendedId = "";
        for(int i=0; i<ids.size(); i++){
            appendedId += String.valueOf(ids.get(i));
            if(i != ids.size()-1){
                appendedId += " ,";
            }
        }
        System.out.println(appendedId);
        String sql = "DELETE FROM user WHERE id IN (" + appendedId +" )";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; 
            
        } catch(SQLException e){
            e.printStackTrace();
        }
            return false;
    }
    
    public int getUserCount(String roleType){
        String sql = "";
        int userCount;
        
        switch(roleType){
            case "Admin":
                sql = "SELECT COUNT(*) AS count FROM user WHERE role_id = 1 ";
                break;
            case  "Accounting":
                sql = "SELECT COUNT(*) AS count FROM user WHERE role_id = 2 ";
                break;
            case "Staff":
                sql = "SELECT COUNT(*) AS count FROM user WHERE role_id = 3 ";
                break;
            case "Student":
                sql = "SELECT COUNT(*) AS count FROM user WHERE role_id = 4 ";
                break;
            default:
                throw new IllegalArgumentException("Invalid role type provided");
        }
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    userCount = rs.getInt("count");
                    return userCount;
                }
            }
            

        }
        catch(SQLException e){
                e.printStackTrace();
        }
        return 0;
    }
    
    public boolean updateUserPasswordHash(String hash, int id){
        String sql = "UPDATE user SET password_hash = ? WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setString(1, hash);
            stmt.setInt(2, id);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
                e.printStackTrace();
        }
        return false;
    }
    
    public boolean updateUserStatus(int statusId, int userId){
        String sql = "UPDATE user SET user_status_id = ? WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, statusId);
            stmt.setInt(2, userId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
                e.printStackTrace();
        }
        return false;
    }
}
