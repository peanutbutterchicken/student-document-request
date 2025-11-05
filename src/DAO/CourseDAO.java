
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
    
    public Course getCourseById(int courseId){
        Course course = null;
        String sql = "SELECT * FROM course WHERE id = ?";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1, courseId);
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    course = new Course();
                    course.setID(rs.getInt("id"));
                    course.setName(rs.getString("name"));
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return course;
    }
    
    public boolean addCourse(Course course){
        String sql = "INSERT INTO course(name) VALUES(?)";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, course.getName());            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
    
    public boolean updateCourseById(Course course, int courseId){
        String sql = "UPDATE course SET name = ? WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, course.getName());
            stmt.setInt(2, courseId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
}
