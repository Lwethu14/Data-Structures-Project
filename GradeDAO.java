package datamodelsproject;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class GradeDAO {
    
    public boolean saveGrade(Grade grade) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            // Check if student exists
            if (!studentExists(conn, grade.getStudentId())) {
                JOptionPane.showMessageDialog(null, "Student ID does not exist!");
                return false;
            }
            
            // Check if grade already exists for this student
            if (gradeExists(conn, grade.getStudentId())) {
                JOptionPane.showMessageDialog(null, "Grade already exists for this student. Use Update instead.");
                return false;
            }
            
            grade.calculateGPA();
            
            String sql = "INSERT INTO grades (student_id, infosys, oop2, datamodels, networks, gpa) VALUES (?, ?, ?, ?, ?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, grade.getStudentId());
            pst.setDouble(2, grade.getInformationSystems());
            pst.setDouble(3, grade.getOop2());
            pst.setDouble(4, grade.getDataModels());
            pst.setDouble(5, grade.getComputerNetworks());
            pst.setDouble(6, grade.getGpa());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error saving grade: " + e.getMessage());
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
    
    public boolean updateGrade(Grade grade) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            if (!studentExists(conn, grade.getStudentId())) {
                JOptionPane.showMessageDialog(null, "Student ID does not exist!");
                return false;
            }
            
            grade.calculateGPA();
            
            String sql = "UPDATE grades SET infosys=?, oop2=?, datamodels=?, networks=?, gpa=? WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setDouble(1, grade.getInformationSystems());
            pst.setDouble(2, grade.getOop2());
            pst.setDouble(3, grade.getDataModels());
            pst.setDouble(4, grade.getComputerNetworks());
            pst.setDouble(5, grade.getGpa());
            pst.setInt(6, grade.getStudentId());
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error updating grade: " + e.getMessage());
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
    
    public boolean deleteGrade(int studentId) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM grades WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            
            int result = pst.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error deleting grade: " + e.getMessage());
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
    
    public ArrayList<Grade> getAllGrades() {
        ArrayList<Grade> grades = new ArrayList<Grade>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT * FROM grades";
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Grade grade = new Grade();
    
                grade.setStudentId(rs.getInt("student_id"));
                grade.setInformationSystems(rs.getDouble("infosys"));
                grade.setOop2(rs.getDouble("oop2"));
                grade.setDataModels(rs.getDouble("datamodels"));
                grade.setComputerNetworks(rs.getDouble("networks"));
                grade.setGpa(rs.getDouble("gpa"));
                grades.add(grade);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving grades: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return grades;
    }
    
    public Grade getGradeByStudentId(int studentId) {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        Grade grade = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM grades WHERE student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            rs = pst.executeQuery();
            
            if (rs.next()) {
                grade = new Grade();
                
                grade.setStudentId(rs.getInt("student_id"));
                grade.setInformationSystems(rs.getDouble("infosys"));
                grade.setOop2(rs.getDouble("oop2"));
                grade.setDataModels(rs.getDouble("datamodels"));
                grade.setComputerNetworks(rs.getDouble("networks"));
                grade.setGpa(rs.getDouble("gpa"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving grade: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return grade;
    }
    
    private boolean studentExists(Connection conn, int studentId) throws SQLException {
        PreparedStatement pst = conn.prepareStatement("SELECT student_id FROM students WHERE student_id=?");
        pst.setInt(1, studentId);
        ResultSet rs = pst.executeQuery();
        boolean exists = rs.next();
        rs.close();
        pst.close();
        return exists;
    }
    
    private boolean gradeExists(Connection conn, int studentId) throws SQLException {
        PreparedStatement pst = conn.prepareStatement("SELECT student_id FROM grades WHERE student_id=?");
        pst.setInt(1, studentId);
        ResultSet rs = pst.executeQuery();
        boolean exists = rs.next();
        rs.close();
        pst.close();
        return exists;
    }
}

