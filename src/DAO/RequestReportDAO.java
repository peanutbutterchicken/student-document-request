
package DAO;

import Database.ConnectionProvider;
import java.sql.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import main.models.RequestReport;

public class RequestReportDAO {
    
    public RequestReport getCompletedRequestCount(String reportType) {
        String sql = "";
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        switch(reportType){
            case "Daily":
                sql = "SELECT COUNT(*) AS count FROM request WHERE request_status_id = 8 AND updated_at = ?";
                break;
            case "Weekly":
                sql = "SELECT COUNT(*) AS count FROM request WHERE request_status_id = 8 AND completion_date BETWEEN DATE_SUB(CURDATE(), INTERVAL 7 DAY) AND CURDATE()";
                break;
            case "Monthly":
                sql = "SELECT COUNT(*) AS count FROM request WHERE request_status_id = 8 AND updated_at LIKE ?";
                break;
            default:
                throw new IllegalArgumentException("Invalid report type provided");
        }
        
        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);){
        
            if(reportType.equals("Daily")){
                stmt.setString(1, today.format(formatter));
            } else if(reportType.equals("Monthly")){
                stmt.setString(1, today.format(formatter).substring(0, 7) + "%");
            }
            
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    int count = rs.getInt("count");
                    return new RequestReport(reportType, count);
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return new RequestReport(reportType, 0);
    }
}
