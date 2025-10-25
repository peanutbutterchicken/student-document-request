
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Document;
import main.models.Request;
import main.models.RequestSummary;
import main.models.User;

public class RequestDAO {
    
    public void addRequest(Request request, List<Document> documents) {
        String sql = "INSERT INTO request(user_id, request_status_id, course_id, student_no, birth_date, birth_place, "
               + "last_sem_attended, present_home_add, name_of_school_last_attended, address_of_school_last_attended, "
               + "student_status_id, purpose_id, created_at, updated_at, remarks, mode_of_delivery_id) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = ConnectionProvider.createConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, User.getCurrentUser().getId());
                stmt.setInt(2, 1);
                stmt.setInt(3, request.getCourseID());
                stmt.setString(4, request.getStudentNo());
                stmt.setString(5, request.getBirthDate());
                stmt.setString(6, request.getBirtPlace());
                stmt.setString(7, request.getLastSemAttended());
                stmt.setString(8, request.getPresentHomeAdd());
                stmt.setString(9, request.getNameOfSchoolLastAttended());
                stmt.setString(10, request.getAddressOfSchoolLastAttended());
                stmt.setInt(11, request.getStudentStatusID());
                stmt.setInt(12, request.getPurpose());
                stmt.setString(13, request.getCreatedAt());
                stmt.setString(14, request.getUpdatedAt());
                stmt.setString(15, request.getRemarks());
                stmt.setInt(16, request.getModeOfDelivery());
                stmt.executeUpdate();

                int requestId = 0;
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        requestId = rs.getInt(1);
                    }
                }

                String docSQL = "INSERT INTO requested_document(request_id, document_id, quantity, total_price) VALUES(?, ?, ?, ?)";
                try (PreparedStatement docStmt = conn.prepareStatement(docSQL)) {
                    for (Document doc : documents) {
                        docStmt.setInt(1, requestId);
                        docStmt.setInt(2, doc.getId());
                        docStmt.setInt(3, doc.getQuantity());
                        docStmt.setInt(4, doc.getTotalPrice());
                        docStmt.addBatch();
                    }
                    docStmt.executeBatch();
                }
            }

            conn.commit();

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public List<RequestSummary> getAllRequestSummary(){
        List<RequestSummary> summaries = new ArrayList<>();
        
        String sql = "SELECT"
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')')SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "p.type AS purpose_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN purpose p ON r.purpose_id = p.id"
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "GROUP BY r.id, r.student_no, c.name, m.type, p.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC;";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            
            while(rs.next()){
                summaries.add(new RequestSummary(
                    rs.getInt("id"),
                    rs.getString("student_no"),
                    rs.getString("course_name"),
                    rs.getString("requested_document"),
                    rs.getString("mode_type"),
                    rs.getString("purpose_type"),
                    rs.getString("created_at"),
                    rs.getString("request_status")
                ));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return summaries;
    }
}
