
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import main.models.Payment;

public class PaymentDAO {
    public void addNewPaymentByRequestId(Payment payment, int requestId){
        String datePaid = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String paySQL = "INSERT INTO payment_info (request_id, reference_no, amount, date_paid) VALUES (?, ?, ?, ?)";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement payStmt = conn.prepareStatement(paySQL);
            ){
                payStmt.setInt(1, requestId);
                payStmt.setString(2, payment.getReferenceNo());
                payStmt.setInt(3, payment.getAmount());
                payStmt.setString(4, datePaid);
                payStmt.executeUpdate();

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    public Payment getPaymentByRequestId(int id){
        String sql = "SELECT * FROM payment_info WHERE request_id = ?";
        Payment payment = null;
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ){
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    payment = new Payment();
                    payment.setId(rs.getInt("id"));
                    payment.setReferenceNo(rs.getString("reference_no"));
                    payment.setAmount(rs.getInt("Amount"));
                    payment.setDatePaid(rs.getString("date_paid"));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return payment;
    }
    
        public int getTotalPaymentRevenueToday(){
            int revenueToday = 0;
            String sql = "SELECT SUM(p.amount) AS revenue_today " +
                        "FROM payment_info p " +
                        "JOIN request r ON p.request_id = r.id " +
                        "WHERE r.request_status_id IN (3, 5, 6, 7, 8) " +
                        "AND DATE(r.updated_at) = CURRENT_DATE ";
            try(
                Connection conn = ConnectionProvider.createConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
                try(ResultSet rs = stmt.executeQuery()){
                    if(rs.next()){
                        double sum = rs.getDouble("revenue_today");
                        revenueToday = (int) sum;
                    }
                    return revenueToday;
                }
            }
            catch (SQLException e){
                e.printStackTrace();
            }
            return 0;
    }
    
    public int getTotalRevenueByDateRange(String fromDate, String toDate) {
        int totalRevenue = 0;
        String sql = "SELECT SUM(p.amount) AS total_revenue "
                   + "FROM payment_info p "
                   + "JOIN request r ON p.request_id = r.id "
                   + "WHERE DATE(p.verified_at) BETWEEN ? AND ? " // verified payment lang dapat
                   + "AND r.request_status_id IN (3, 5, 6, 7, 8)";

        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, fromDate);
            stmt.setString(2, toDate);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    totalRevenue = rs.getInt("total_revenue");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return totalRevenue;
    }
}