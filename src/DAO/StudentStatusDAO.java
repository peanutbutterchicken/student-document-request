
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Document;
import main.models.StudentStatus;


public class StudentStatusDAO {
    public List<StudentStatus> getAllStudentStatus(){
        List<StudentStatus> studentStatus = new ArrayList<>();
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from student_status")
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                StudentStatus stat = new StudentStatus();
                stat.setID(rs.getInt("id"));
                stat.setType(rs.getString("type"));
                studentStatus.add(stat);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return studentStatus;
    
    }
}
