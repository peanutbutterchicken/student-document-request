
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import main.models.SystemEmailCredential;

public class SystemEmailCredentialDAO {
    SystemEmailCredential systemCredential = null;
    
    public SystemEmailCredential getSystemEmailCredential(){
        String sql = "SELECT * FROM system_email_service_credential";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    systemCredential = new SystemEmailCredential();
                    systemCredential.setProviderName(rs.getString("provider_name"));
                    systemCredential.setEmail(rs.getString("email"));
                    systemCredential.setAppPassword(rs.getString("app_password"));
                }
            }
        
        }catch(SQLException e){
            e.printStackTrace();
        }
        return systemCredential;
    }
    
    public boolean setSystemEmailCredential(String providerName, String email, String appPassword){
        String sql = "UPDATE system_email_service_credential SET provider_name = ?, email = ?, app_password = ? WHERE id = 1";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, providerName);
            stmt.setString(2, email);
            stmt.setString(3, appPassword);
                        
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
