package datamodelsproject;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class CourseDAO {
    
    public boolean saveCourse(Course course) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO courses (course_code, course_name, credits, description) VALUES (?, ?, ?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setString(1, course.getCode());
            pst.setString(2, course.getCourseName());
            pst.setInt(3, course.getCredits());
            pst.setString(4, course.getDescription());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(null, "Course code already exists!");
            } else {
                JOptionPane.showMessageDialog(null, "Error saving course: " + e.getMessage());
            }
            return false;
        } finally {
            try {
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public boolean updateCourse(Course course) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE courses SET course_name=?, credits=?, description=? WHERE course_code=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, course.getCourseName());
            pst.setInt(2, course.getCredits());
            pst.setString(3, course.getDescription());
            pst.setString(4, course.getCode());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error updating course: " + e.getMessage());
            return false;
        } finally {
            try {
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public boolean deleteCourse(String code) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM courses WHERE course_code=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, code);
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error deleting course: " + e.getMessage());
            return false;
        } finally {
            try {
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public ArrayList<Course> getAllCourses() {
        ArrayList<Course> courses = new ArrayList<Course>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT * FROM courses";
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Course course = new Course();
                course.setCode(rs.getString("course_code"));
                course.setCourseName(rs.getString("course_name"));
                course.setCredits(rs.getInt("credits"));
                course.setDescription(rs.getString("description"));
                courses.add(course);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving courses: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return courses;
    }
    
    public Course getCourseByCode(String code) {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Course course = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM courses WHERE course_code=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, code);
            rs = pst.executeQuery();
            
            if (rs.next()) {
                course = new Course();
                course.setCode(rs.getString("course_code"));
                course.setCourseName(rs.getString("course_name"));
                course.setCredits(rs.getInt("credits"));
                course.setDescription(rs.getString("description"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving course: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return course;
    }
}

