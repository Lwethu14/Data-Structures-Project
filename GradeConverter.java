package datamodelsproject;

import java.awt.Color;

/**
 * Grade Letter Conversion System
 * Converts numerical grades to letter grades
 */
public class GradeConverter {
    
    /**
     * Convert numerical GPA to letter grade
     * @param gpa Numerical GPA (0-100)
     * @return Letter grade (A+, A, A-, B+, B, etc.)
     */
    public static String getLetterGrade(double gpa) {
        if (gpa >= 95.0) return "A+";
        else if (gpa >= 90.0) return "A";
        else if (gpa >= 85.0) return "A-";
        else if (gpa >= 80.0) return "B+";
        else if (gpa >= 75.0) return "B";
        else if (gpa >= 70.0) return "B-";
        else if (gpa >= 65.0) return "C+";
        else if (gpa >= 60.0) return "C";
        else if (gpa >= 55.0) return "C-";
        else if (gpa >= 50.0) return "D";
        else return "F";
    }
    
    /**
     * Get grade point value for letter grade
     * @param letterGrade Letter grade
     * @return Grade point (4.0 scale)
     */
    public static double getGradePoint(String letterGrade) {
        if (letterGrade.equals("A+")) return 4.0;
        else if (letterGrade.equals("A")) return 4.0;
        else if (letterGrade.equals("A-")) return 3.7;
        else if (letterGrade.equals("B+")) return 3.3;
        else if (letterGrade.equals("B")) return 3.0;
        else if (letterGrade.equals("B-")) return 2.7;
        else if (letterGrade.equals("C+")) return 2.3;
        else if (letterGrade.equals("C")) return 2.0;
        else if (letterGrade.equals("C-")) return 1.7;
        else if (letterGrade.equals("D")) return 1.0;
        else return 0.0;
    }
    
    /**
     * Get color for grade visualization
     * @param gpa Numerical GPA
     * @return Color object
     */
    public static Color getGradeColor(double gpa) {
        if (gpa >= 90.0) return new Color(76, 175, 80);      // Green
        else if (gpa >= 80.0) return new Color(139, 195, 74); // Light Green
        else if (gpa >= 70.0) return new Color(255, 193, 7);  // Yellow
        else if (gpa >= 60.0) return new Color(255, 152, 0);  // Orange
        else if (gpa >= 50.0) return new Color(255, 87, 34);  // Deep Orange
        else return new Color(244, 67, 54);                    // Red
    }
    
    /**
     * Get description for letter grade
     * @param letterGrade Letter grade
     * @return Description
     */
    public static String getGradeDescription(String letterGrade) {
        if (letterGrade.equals("A+") || letterGrade.equals("A")) 
            return "Excellent";
        else if (letterGrade.equals("A-") || letterGrade.equals("B+")) 
            return "Very Good";
        else if (letterGrade.equals("B") || letterGrade.equals("B-")) 
            return "Good";
        else if (letterGrade.equals("C+") || letterGrade.equals("C")) 
            return "Satisfactory";
        else if (letterGrade.equals("C-") || letterGrade.equals("D")) 
            return "Pass";
        else 
            return "Fail";
    }
    
    /**
     * Check if grade qualifies for Honor Roll
     * @param gpa Numerical GPA
     * @return true if Honor Roll (GPA >= 85)
     */
    public static boolean isHonorRoll(double gpa) {
        return gpa >= 85.0;
    }
    
    /**
     * Check if grade qualifies for Dean's List
     * @param gpa Numerical GPA
     * @return true if Dean's List (GPA >= 90)
     */
    public static boolean isDeansList(double gpa) {
        return gpa >= 90.0;
    }
    
    /**
     * Get academic standing based on GPA
     * @param gpa Numerical GPA
     * @return Academic standing
     */
    public static String getAcademicStanding(double gpa) {
        if (gpa >= 90.0) return "Dean's List";
        else if (gpa >= 85.0) return "Honor Roll";
        else if (gpa >= 70.0) return "Good Standing";
        else if (gpa >= 60.0) return "Satisfactory";
        else if (gpa >= 50.0) return "Academic Warning";
        else return "Academic Probation";
    }
    
    /**
     * Get all grading scale information
     * @return String with complete grading scale
     */
    public static String getGradingScale() {
        StringBuilder scale = new StringBuilder();
        scale.append("GRADING SCALE\n");
        scale.append("═════════════════════════════\n");
        scale.append("A+  95-100  Excellent\n");
        scale.append("A   90-94   Excellent\n");
        scale.append("A-  85-89   Very Good\n");
        scale.append("B+  80-84   Very Good\n");
        scale.append("B   75-79   Good\n");
        scale.append("B-  70-74   Good\n");
        scale.append("C+  65-69   Satisfactory\n");
        scale.append("C   60-64   Satisfactory\n");
        scale.append("C-  55-59   Pass\n");
        scale.append("D   50-54   Pass\n");
        scale.append("F   0-49    Fail\n");
        scale.append("═════════════════════════════\n");
        scale.append("Honor Roll: GPA ≥ 85\n");
        scale.append("Dean's List: GPA ≥ 90\n");
        return scale.toString();
    }
}

