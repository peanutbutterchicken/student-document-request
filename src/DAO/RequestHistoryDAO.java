
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.RequestHistory;

public class RequestHistoryDAO {
    
    public List<RequestHistory> getAllRequestHistory(){
        List<RequestHistory> historyList = new ArrayList<>();
        RequestHistory history;
        
        String sql = "SELECT "
                + "rh.id, "
                + "rh.request_id, "
                + "r.type AS role_type, "
                + "u.lastname, "
                + "rh.created_at, "
                + "rh.notes, "
                + "rs.type AS request_status_type "
                + "FROM request_history rh "
                + "JOIN user u ON rh.changed_by = u.id "
                + "JOIN role r on u.role_id = r.id "
                + "JOIN request_status rs ON rh.request_status_id = rs.id "
                + "ORDER BY rh.created_at DESC ";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    history = new RequestHistory();
                    history.setId(rs.getInt("id"));
                    history.setRequestId(rs.getInt("request_id"));
                    history.setChangedByRoleAndName(rs.getString("role_type") + " - " + rs.getString("lastname"));   
                    history.setCreatedAt(rs.getString("created_at"));
                    history.setNote(rs.getString("notes"));
                    history.setRequestStatusType(rs.getString("request_status_type"));
                    historyList.add(history);
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return historyList;
    }
    
    public RequestHistory getRequestHistoryByRequestId(int id){
        RequestHistory his = null;
        String sql = "SELECT "
                + "rh.*, "
                + "r.type AS role_type, "
                + "u.lastname, "
                + "rs.type AS request_status "
                + "FROM request_history rh "
                + "JOIN user u ON rh.changed_by = u.id "
                + "JOIN role r ON u.role_id = r.id "
                + "JOIN request_status rs ON rh.request_status_id = rs.id "
                + "WHERE request_id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    his = new RequestHistory();
                    his.setId(rs.getInt("id"));
                    his.setRequestId(rs.getInt("request_id"));
                    his.setChangedBy(rs.getInt("changed_by"));
                    his.setChangedByRoleAndName(rs.getString("role_type") + " - " + rs.getString("lastname"));   
                    his.setCreatedAt(rs.getString("created_at"));
                    his.setNote(rs.getString("notes"));
                    his.setRequestStatusType(rs.getString("request_status"));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return his;
    }
}
