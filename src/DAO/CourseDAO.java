
package DAO;

import Database.ConnectionProvider;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.models.Course;
import main.models.CourseStatus;


public class CourseDAO {
    
    public List<Course> getAvailableCourse(){
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT "
                + "c.*, "
                + "cs.type AS course_status "
                + "FROM course c "
                + "JOIN course_status cs ON c.course_status_id = cs.id "
                + "WHERE course_status_id = 1";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Course course = new Course();
                course.setID(rs.getInt("id"));
                course.setName(rs.getString("name"));
                course.setCourseStatus(rs.getString("course_status"));
                courses.add(course);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return courses;
    }
    
    public List<Course> getAllCourse(){
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT "
                + "c.*, "
                + "cs.type AS course_status "
                + "FROM course c "
                + "JOIN course_status cs ON c.course_status_id = cs.id ";
        
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Course course = new Course();
                course.setID(rs.getInt("id"));
                course.setName(rs.getString("name"));
                course.setCourseStatus(rs.getString("course_status"));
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
        String sql = "SELECT "
                + "c.*, "
                + "cs.type AS course_status "
                + "FROM course c "
                + "JOIN course_status cs ON c.course_status_id = cs.id "
                + "WHERE c.id = ?";
        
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
                    course.setCourseStatusId(rs.getInt("course_status_id"));
                    course.setCourseStatus(rs.getString("course_status"));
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
        String sql = "UPDATE course SET name = ?, course_status_id = ? WHERE id = ?";
        try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setString(1, course.getName());
            stmt.setInt(2, course.getCourseStatusId());
            stmt.setInt(3, courseId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }  
        return false;
    }
    
    public List<CourseStatus> getAllCourseStatus(){
        List<CourseStatus> stats = new ArrayList<>();
        String sql = "SELECT * FROM course_status";
        
       try(
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    CourseStatus stat = new CourseStatus();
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
    
    public List<Course> search(String search) {
        List<Course> courses = new ArrayList<>();

        String sql = "SELECT "
                + "c.id, "
                + "c.name, "
                + "c.course_status_id, "
                + "cs.type AS course_status "
                + "FROM course c "
                + "JOIN course_status cs ON c.course_status_id = cs.id "
                + "WHERE c.id LIKE ? "
                + "OR c.name LIKE ? "
                + "OR cs.type LIKE ? "
                + "ORDER BY c.id ASC";
        try (
            Connection conn = ConnectionProvider.createConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            String pattern = "%" + search + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Course c = new Course();
                    c.setID(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setCourseStatus(rs.getString("course_status"));
                    courses.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }
    
}
