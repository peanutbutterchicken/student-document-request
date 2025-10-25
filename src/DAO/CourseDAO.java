
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Course;


public class CourseDAO {
    
    public List<Course> getAllCourse(){
        List<Course> courses = new ArrayList<>();
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement("select * from course")
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Course course = new Course();
                course.setID(rs.getInt("id"));
                course.setName(rs.getString("name"));
                courses.add(course);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return courses;
    }
}
