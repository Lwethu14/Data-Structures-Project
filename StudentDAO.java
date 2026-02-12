package datamodelsproject;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class StudentDAO {
    
    public boolean saveStudent(Student student) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO students (first_name, last_name, email, contact) VALUES (?, ?, ?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setString(1, student.getFirstName());
            pst.setString(2, student.getLastName());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getContact());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error saving student: " + e.getMessage());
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
    
    public boolean updateStudent(Student student) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE students SET first_name=?, last_name=?, email=?, contact=? WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, student.getFirstName());
            pst.setString(2, student.getLastName());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getContact());
            pst.setInt(5, student.getId());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error updating student: " + e.getMessage());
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
    
    public boolean deleteStudent(int id) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM students WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage());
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
    
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<Student>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT * FROM students";
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setEmail(rs.getString("email"));
                student.setContact(rs.getString("contact"));
                students.add(student);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving students: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return students;
    }
    
    public Student getStudentById(int id) {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Student student = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM students WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();
            
            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setEmail(rs.getString("email"));
                student.setContact(rs.getString("contact"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving student: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return student;
    }
    
    public int getNextId() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        int nextId = 9020;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT MAX(student_id) as max_id FROM students";
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                int maxId = rs.getInt("max_id");
                if (maxId >= 9020) {
                    nextId = maxId + 1;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error getting next ID: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return nextId;
    }
}
