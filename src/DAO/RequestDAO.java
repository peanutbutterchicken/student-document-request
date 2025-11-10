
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
    
    private int totalAmount = 0;
    
    public void addRequest(Request request, List<Document> documents) {
        String sql = "INSERT INTO request(user_id, request_status_id, course_id, student_no, birth_date, birth_place, "
               + "last_sem_attended, present_home_add, name_of_school_last_attended, address_of_school_last_attended, "
               + "student_status_id, purpose_id, created_at, updated_at, remarks, mode_of_delivery_id, contact_no) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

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
                stmt.setString(17, request.getContactNo());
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
                        totalAmount += doc.getTotalPrice();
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
        
        String sql = "SELECT "
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "WHERE user_id = ? "
                + "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC; ";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, User.getCurrentUser().getId());
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    summaries.add(new RequestSummary(
                        rs.getInt("id"),
                        rs.getString("student_no"),
                        rs.getString("course_name"),
                        rs.getString("requested_documents"),
                        rs.getString("mode_type"),
                        rs.getString("created_at"),
                        rs.getString("request_status")
                    ));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return summaries;
    }
    
    public List<RequestSummary> loadAllRequestSummaryForAdmin(){
        List<RequestSummary> summaries = new ArrayList<>();
        String sql = "SELECT "
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "WHERE rs.type NOT IN (?, ?) "
                + "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC; ";
        
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setString(1, "AWAITING_PAYMENT"); // 1 = AWAITING_PAYMENT
            stmt.setString(2, "COMPLETED"); // 8 = COMPLETED
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                summaries.add(new RequestSummary(
                    rs.getInt("id"),
                    rs.getString("student_no"),
                    rs.getString("course_name"),
                    rs.getString("requested_documents"),
                    rs.getString("mode_type"),
                    rs.getString("created_at"),
                    rs.getString("request_status")
                ));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return summaries;
    }
    
    public List<RequestSummary> loadAllRequestSummaryForAccounting(){
        List<RequestSummary> summaries = new ArrayList<>();
        String sql = "SELECT "
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "WHERE rs.type NOT IN (?, ?, ?, ?, ?, ?, ?) "
                + "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC; ";
        
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setString(1, "AWAITING_PAYMENT");
            stmt.setString(2, "PAYMENT_VERIFIED");
            stmt.setString(3, "PAYMENT_REJECTED");
            stmt.setString(4, "PROCESSING_DOCUMENT");
            stmt.setString(5, "RELEASED");
            stmt.setString(6, "READY_FOR_RELEASE");
            stmt.setString(7, "COMPLETED");
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                summaries.add(new RequestSummary(
                    rs.getInt("id"),
                    rs.getString("student_no"),
                    rs.getString("course_name"),
                    rs.getString("requested_documents"),
                    rs.getString("mode_type"),
                    rs.getString("created_at"),
                    rs.getString("request_status")
                ));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return summaries;
    }
    
    public List<RequestSummary> loadAllRequestSummaryForStaff(){
        List<RequestSummary> summaries = new ArrayList<>();
        String sql = "SELECT "
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "WHERE rs.type NOT IN (?, ?, ?, ?) "
                + "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC; ";
        
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setString(1, "AWAITING_PAYMENT");
            stmt.setString(2, "PAYMENT_SUBMITTED");
            stmt.setString(3, "PAYMENT_REJECTED");
            stmt.setString(4, "COMPLETED");
            
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                summaries.add(new RequestSummary(
                    rs.getInt("id"),
                    rs.getString("student_no"),
                    rs.getString("course_name"),
                    rs.getString("requested_documents"),
                    rs.getString("mode_type"),
                    rs.getString("created_at"),
                    rs.getString("request_status")
                ));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return summaries;
    }
    
    public boolean updateRequestStatus(int requestStatusId, int requestId) {
        final String sql1 = "UPDATE request SET request_status_id = ?, updated_at = NOW() WHERE id = ?";
        final String sql2 = "UPDATE payment_info SET verified_by = ?, verified_at = NOW() WHERE request_id = ?"; 

        Connection conn = null;
        boolean success = false;

        try {
            conn = ConnectionProvider.createConnection();
            conn.setAutoCommit(false); 

            try (PreparedStatement stmt1 = conn.prepareStatement(sql1);
                 PreparedStatement stmt2 = conn.prepareStatement(sql2)) {

                stmt1.setInt(1, requestStatusId);
                stmt1.setInt(2, requestId);
                int rows1 = stmt1.executeUpdate();

                int currentUserId = User.getCurrentUser().getId();
                stmt2.setInt(1, currentUserId);
                stmt2.setInt(2, requestId); 
                int rows2 = stmt2.executeUpdate();

                if (rows1 > 0 && rows2 > 0) {
                    conn.commit();
                    success = true;
                } else {
                    conn.rollback();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException rollbackEx) { /* ignored */ }
            }
            success = false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); } catch (SQLException ignore) {}
                try { conn.close(); } catch (SQLException ignore) {}
            }
        }
        return success;
    }
   
    public Request getLatestRequest() {
        Request req = null;
        String sql = "SELECT * FROM request WHERE user_id = ? ORDER BY created_at DESC LIMIT 1";

        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, User.getCurrentUser().getId());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    req = new Request(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("request_status_id"),
                        rs.getInt("course_id"),
                        rs.getString("student_no"),
                        rs.getString("birth_date"),
                        rs.getString("birth_place"),
                        rs.getString("last_sem_attended"),
                        rs.getString("present_home_add"),
                        rs.getString("name_of_school_last_attended"),
                        rs.getString("address_of_school_last_attended"),
                        rs.getInt("student_status_id"),
                        rs.getInt("purpose_id"),
                        rs.getString("created_at"),
                        rs.getString("updated_at"),
                        rs.getString("remarks"),
                        rs.getInt("mode_of_delivery_id")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return req;
    }

    public List<Request> getRequestFullDetails(){
        List<Request> request = new ArrayList<>();
        
        String sql = "";
        
        
        return request;
    }

    public List<RequestSummary> search(String search) {
        List<RequestSummary> summaries = new ArrayList<>();

        String sql = "SELECT "
                + "r.id, "
                + "r.student_no, "
                + "c.name AS course_name, "
                + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
                + "m.type AS mode_type, "
                + "r.created_at, "
                + "rs.type AS request_status "
                + "FROM request r "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN requested_document rd ON rd.request_id = r.id "
                + "JOIN document d ON rd.document_id = d.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "WHERE r.id LIKE ? "
                + "OR r.student_no LIKE ?"
                + "OR c.name LIKE ? "
                + "OR d.type LIKE ? "
                + "OR m.type LIKE ? "
                + "OR r.created_at LIKE ? "
                + "OR rs.type LIKE ? "
                + "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type "
                + "ORDER BY r.created_at DESC;";

        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            String pattern = "%" + search + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);
            stmt.setString(5, pattern);
            stmt.setString(6, pattern);
            stmt.setString(7, pattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    summaries.add(new RequestSummary(
                            rs.getInt("id"),
                            rs.getString("student_no"),
                            rs.getString("course_name"),
                            rs.getString("requested_documents"),
                            rs.getString("mode_type"),
                            rs.getString("created_at"),
                            rs.getString("request_status")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return summaries;
    }
    
    public Request getRequestByRequestId(int requestId){
        Request req = null;
        String sql = "SELECT "
                + "r.id, "
                + "r.user_id, "
                + "rs.type AS request_status, "
                + "c.name AS course_name, "
                + "r.student_no, "
                + "r.birth_date, "
                + "r.birth_place, "
                + "r.last_sem_attended, "
                + "r.present_home_add, "
                + "r.name_of_school_last_attended, "
                + "r.address_of_school_last_attended, "
                + "ss.type AS student_status, "
                + "p.type AS purpose_type, "
                + "r.created_at, "
                + "r.updated_at, "
                + "r.remarks, "
                + "m.type AS mode_type, "
                + "r.contact_no "
                + "FROM request r "
                + "JOIN request_status rs ON r.request_status_id = rs.id "
                + "JOIN course c ON r.course_id = c.id "
                + "JOIN student_status ss ON r.student_status_id = ss.id "
                + "JOIN purpose p ON r.purpose_id = p.id "
                + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
                + "WHERE r.id = ? ";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, requestId);
            
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    req = new Request();
                    req.setID(rs.getInt("id"));
                    req.setUserID(rs.getInt("user_id"));
                    req.setRequestStatus(rs.getString("request_status"));
                    req.setCourseName(rs.getString("course_name"));
                    req.setStudentNo(rs.getString("student_no"));
                    req.setBirthDate(rs.getString("birth_date"));
                    req.setBirtPlace(rs.getString("birth_place"));
                    req.setLastSemAttended(rs.getString("last_sem_attended"));
                    req.setPresentHomeAdd(rs.getString("present_home_add"));
                    req.setNameOfSchoolLastAttended(rs.getString("name_of_school_last_attended"));
                    req.setAddressOfSchoolLastAttended(rs.getString("address_of_school_last_attended"));
                    req.setStudentStatus(rs.getString("student_status"));
                    req.setPurposeType(rs.getString("purpose_type"));
                    req.setCreatedAt(rs.getString("created_at"));
                    req.setUpdatedAt(rs.getString("updated_at"));
                    req.setRemarks(rs.getString("remarks"));
                    req.setModeOfDeliveryType(rs.getString("mode_type"));
                    req.setContactNo(rs.getString("contact_no"));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return req;
    }
    
    public int getPendingRequestNo(){
        int activeRequest = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ? AND request_status_id IN (1, 2, 3)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    activeRequest = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return activeRequest;
    }
    
    public int getProcessingRequestNo(){
        int processingRequest = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ? AND request_status_id IN (5)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    processingRequest = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return processingRequest;
    }
   
    public int getReadyForReleaseDocumentNo(){
        int ready = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ? AND request_status_id IN (6)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    ready = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return ready;
    }
    
    public int getReleasedDocumentsNo(){
        int released = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ? AND request_status_id IN (7)";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    released = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return released;
    }
    
    public int getCompletedRequestNo(){
        int comp = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ?  AND request_status_id IN (8)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    comp = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return comp;
    }
    
    public int getMyTotalCompletedRequestToday(){
        int total = 0;
        String sql = "SELECT COUNT(*) AS total FROM request_history WHERE changed_by = ? AND DATE(created_at) = CURDATE()AND request_status_id = 7 "; // query released documents for staff clarity. instead of completed request
                try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    total = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return total;
    }
    
    public int getTotalCompletedRequestToday(){
        int total = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE DATE(updated_at) = CURDATE() AND request_status_id IN (7,8) ";
                try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    total = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return total;
    }
    
    public int getRejectedRequest(){
        int rejected = 0;
        String sql = "SELECT COUNT(*) AS total FROM request WHERE user_id = ? AND request_status_id IN (4)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ){
            stmt.setInt(1, User.getCurrentUser().getId());

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    rejected = rs.getInt("total");
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return rejected;
    }
    
    public boolean addRequestHistory(int requestId, int requestStatusId, String notes){
        String sql = "INSERT INTO request_history(request_id, changed_by, notes, request_status_id) VALUES(?, ?, ?, ?)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, requestId);
            stmt.setInt(2, User.getCurrentUser().getId());
            stmt.setString(3, notes);
            stmt.setInt(4, requestStatusId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public String getRequesterFullNameByRequestId(int requestId){
        String fullname = "";
        String sql = "SELECT "
                + "u.firstname AS firstname, "
                + "u.lastname AS lastname, "
                + "u.middlename AS middlename "
                + "FROM request r "
                + "JOIN user u ON r.user_id = u.id "
                + "WHERE r.id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, requestId);
            try(ResultSet rs = stmt.executeQuery()){
               while(rs.next()){
                   fullname += rs.getString("firstname") + " " +rs.getString("middlename") + ", " + rs.getString("lastname");
               } 
            }
        
        } catch (SQLException e){
            e.printStackTrace();
        }
        return fullname;
    }
    
    public int getActiveRequestCount(){ // active request are request with status of; payment_verified, processing_document, ready_for_release.
        int requestCount;
        String sql = "SELECT COUNT(*) AS count FROM request WHERE request_status_id NOT IN (1,2,4,7,8)";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    requestCount = rs.getInt("count");
                    return requestCount;
                }
            }
        }
        catch(SQLException e){
                e.printStackTrace();
        }
        return 0;
    }
    
    public int getPendingPaymentCount(){
        int pendingPaymentCount;
        String sql = "SELECT COUNT(*) AS count FROM request WHERE request_status_id = 2";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    pendingPaymentCount = rs.getInt("count");
                    return pendingPaymentCount;
                }
            }
        }
        catch(SQLException e){
                e.printStackTrace();
        }
        return 0;
    }
    
//    public List<RequestSummary> getAllRequestSummaryFiltered(String fromDate, String toDate, Integer roleId, Integer userId) {
//        List<RequestSummary> summaries = new ArrayList<>();
//
//        StringBuilder sql = new StringBuilder(
//            "SELECT "
//            + "r.id, "
//            + "r.student_no, "
//            + "c.name AS course_name, "
//            + "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, "
//            + "m.type AS mode_type, "
//            + "r.created_at, "
//            + "rs.type AS request_status "
//            + "FROM request r "
//            + "JOIN user u ON r.user_id = u.id "
//            + "JOIN role ro ON u.role_id = ro.id "
//            + "JOIN course c ON r.course_id = c.id "
//            + "JOIN requested_document rd ON rd.request_id = r.id "
//            + "JOIN document d ON rd.document_id = d.id "
//            + "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id "
//            + "JOIN request_status rs ON r.request_status_id = rs.id "
//            + "WHERE DATE(r.created_at) BETWEEN ? AND ? "
//            + "AND r.request_status_id NOT IN (1, 2, 4) "
//        );
//
//        if (roleId != null) {
//            sql.append("AND u.role_id = ? ");
//        }
//        if (userId != null) {
//            sql.append("AND u.id = ? ");
//        }
//
//        sql.append("GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type ")
//           .append("ORDER BY r.created_at ASC;");
//
//        try (
//            Connection conn = ConnectionProvider.createConnection();
//            PreparedStatement stmt = conn.prepareStatement(sql.toString())
//        ) {
//            int index = 1;
//            stmt.setString(index++, fromDate);
//            stmt.setString(index++, toDate);
//
//            if (roleId != null) stmt.setInt(index++, roleId);
//            if (userId != null) stmt.setInt(index++, userId);
//
//            try (ResultSet rs = stmt.executeQuery()) {
//                while (rs.next()) {
//                    summaries.add(new RequestSummary(
//                        rs.getInt("id"),
//                        rs.getString("student_no"),
//                        rs.getString("course_name"),
//                        rs.getString("requested_documents"),
//                        rs.getString("mode_type"),
//                        rs.getString("created_at"),
//                        rs.getString("request_status")
//                    ));
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return summaries;
//    }
    public List<RequestSummary> getAllRequestSummaryFiltered(String fromDate, String toDate) {
        List<RequestSummary> summaries = new ArrayList<>();

        String sql =
            "SELECT " +
            "r.id, " +
            "r.student_no, " +
            "c.name AS course_name, " +
            "GROUP_CONCAT(CONCAT(d.type, ' (', rd.quantity, ')') SEPARATOR ', ') AS requested_documents, " +
            "m.type AS mode_type, " +
            "r.created_at, " +
            "rs.type AS request_status " +
            "FROM request r " +
            "JOIN user u ON r.user_id = u.id " +
            "JOIN course c ON r.course_id = c.id " +
            "JOIN requested_document rd ON rd.request_id = r.id " +
            "JOIN document d ON rd.document_id = d.id " +
            "JOIN mode_of_delivery m ON r.mode_of_delivery_id = m.id " +
            "JOIN request_status rs ON r.request_status_id = rs.id " +
            "WHERE DATE(r.updated_at) BETWEEN ? AND ? " +
            "AND r.request_status_id NOT IN (1, 2, 4) " +
            "GROUP BY r.id, r.student_no, c.name, m.type, r.created_at, rs.type " +
            "ORDER BY r.created_at ASC;";

        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, fromDate);
            stmt.setString(2, toDate);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    summaries.add(new RequestSummary(
                        rs.getInt("id"),
                        rs.getString("student_no"),
                        rs.getString("course_name"),
                        rs.getString("requested_documents"),
                        rs.getString("mode_type"),
                        rs.getString("created_at"),
                        rs.getString("request_status")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return summaries;
    }
}
