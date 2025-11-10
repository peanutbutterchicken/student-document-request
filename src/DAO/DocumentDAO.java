
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Document;
import main.models.DocumentStatus;

public class DocumentDAO {
    
    public List<Document> getAvailableDocuments(){
        List<Document> documents = new ArrayList<>();
        String sql = "SELECT "
                + "d.*, "
                + "ds.type AS document_status "
                + "FROM document d "
                + "JOIN document_status ds ON d.document_status_id = ds.id "
                + "WHERE document_status_id = 1 ";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Document doc = new Document();
                doc.setId(rs.getInt("id"));
                doc.setName(rs.getString("type"));
                doc.setDescription(rs.getString("description"));
                doc.setPrice(rs.getInt("price"));
                doc.setStatus(rs.getString("document_status"));
                documents.add(doc);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return documents;
    }
    
    public List<Document> getAllDocuments(){
        List<Document> documents = new ArrayList<>();
        String sql = "SELECT "
                + "d.*, "
                + "ds.type AS document_status "
                + "FROM document d "
                + "JOIN document_status ds ON d.document_status_id = ds.id ";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Document doc = new Document();
                doc.setId(rs.getInt("id"));
                doc.setName(rs.getString("type"));
                doc.setDescription(rs.getString("description"));
                doc.setPrice(rs.getInt("price"));
                doc.setStatus(rs.getString("document_status"));
                documents.add(doc);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return documents;
    }
    
    public List<Document> getSelectedDocuments(int requestId){
        List<Document> docs = new ArrayList<>();
        String sql = "SELECT "
                + "d.id AS document_id, "
                + "d.type AS document_type, "
                + "d.description AS description, "
                + "d.price AS price "
                + "FROM requested_document rd "
                + "JOIN document d on rd.document_id = d.id "
                + "WHERE rd.request_id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, requestId);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                Document doc = new Document();
                doc.setId(rs.getInt("document_id"));
                doc.setName(rs.getString("document_type"));
                doc.setDescription(rs.getString("description"));
                doc.setPrice(rs.getInt("price"));
                docs.add(doc);
            }
        }
        catch(SQLException e) {
         e.printStackTrace();
        }
        return docs;
    }
    
    public Document getDocumentById(int documentId){
        Document document = null;
        String sql = "SELECT "
                + "d.id, "
                + "d.type, "
                + "d.description, "
                + "d.price, "
                + "d.document_status_id, "
                + "ds.type AS document_status "
                + "FROM document d "
                + "JOIN document_status ds ON d.document_status_id = ds.id "
                + "WHERE d.id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1, documentId);
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    document = new Document();
                    document.setId(rs.getInt("id"));
                    document.setName(rs.getString("type"));
                    document.setDescription(rs.getString("description"));
                    document.setPrice(rs.getInt("price"));
                    document.setStatusId(rs.getInt("document_status_id"));
                    document.setStatus(rs.getString("document_status"));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return document;
    }
    
    public boolean addDocument(Document document){
        String sql = "INSERT INTO document(type, description, price) VALUES(?, ? ,?)";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, document.getName());
            stmt.setString(2, document.getDescription());  
            stmt.setInt(3, document.getPrice());
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
    
    public boolean updateDocumentById(Document document, int documentId){
        String sql = "UPDATE document SET type = ?, description = ?, price = ?, document_status_id = ? WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, document.getName());
            stmt.setString(2, document.getDescription());
            stmt.setInt(3, document.getPrice());
             stmt.setInt(4, document.getStatusId());
            stmt.setInt(5,documentId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
    
    public List<DocumentStatus> getAllDocumentStatus(){
        List<DocumentStatus> stats = new ArrayList<>();
        String sql = "SELECT * FROM document_status";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            try(ResultSet rs  = stmt.executeQuery()){
                while(rs.next()){
                    DocumentStatus stat = new DocumentStatus();
                    stat.setId(rs.getInt("id"));
                    stat.setType(rs.getString("type"));
                    stats.add(stat);
                }
            }
            
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return stats;
    }
    
    public List<Document> search(String search) {
        List<Document> docs = new ArrayList<>();

        String sql = "SELECT "
                + "d.*, "
                + "ds.type AS document_status "
                + "FROM document d "
                + "JOIN document_status ds ON d.document_status_id = ds.id "
                + "WHERE d.id LIKE ? "
                + "OR d.type LIKE ? "
                + "OR d.price LIKE ? "
                + "OR ds.type LIKE ? "
                + "ORDER BY d.id ASC";
        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            String pattern = "%" + search + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Document d = new Document();
                    d.setId(rs.getInt("id"));
                    d.setName(rs.getString("type"));
                    d.setDescription(rs.getString("description"));
                    d.setPrice(rs.getInt("price"));
                    d.setStatus(rs.getString("document_status"));
                    docs.add(d);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return docs;
    }
}
