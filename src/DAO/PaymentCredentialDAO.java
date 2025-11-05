
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import main.models.PaymentCredential;

public class PaymentCredentialDAO {
    
    public PaymentCredential getPaymentCredentials(){
        PaymentCredential cred = new PaymentCredential();
        String sql = "SELECT * FROM payment_credential";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                cred.setAccountName(rs.getString("account_name"));
                cred.setGcashNumber(rs.getString("gcash_number")); // to-do: change 'gcash' into 'account'
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        
        return cred;
    } 
    
    public boolean setPaymentCredentials(String accountName, String accountNumber){
        String sql = "UPDATE payment_credential SET account_name = ?, gcash_number = ? WHERE id = 1";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, accountName);
            stmt.setString(2, accountNumber);
                        
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
