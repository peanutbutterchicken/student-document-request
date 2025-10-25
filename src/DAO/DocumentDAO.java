
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Document;

public class DocumentDAO {
    
    public List<Document> getAllDocuments(){
        List<Document> documents = new ArrayList<>();
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from document")
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Document doc = new Document();
                doc.setId(rs.getInt("id"));
                doc.setName(rs.getString("type"));
                doc.setDescription(rs.getString("description"));
                doc.setPrice(rs.getInt("price"));
                documents.add(doc);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return documents;
    }
}
