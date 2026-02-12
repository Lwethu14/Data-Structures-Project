package datamodelsproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Student Performance Analytics
 * Analyzes student performance and generates insights
 */
public class PerformanceAnalytics {
    
    /**
     * Calculate overall class statistics
     */
    public static class ClassStatistics {
        public double averageGPA;
        public double highestGPA;
        public double lowestGPA;
        public double medianGPA;
        public double standardDeviation;
        public int totalStudents;
        public int honorRollCount;
        public int deansListCount;
        public int failingCount;
        
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CLASS STATISTICS\n");
            sb.append("════════════════════════════════\n");
            sb.append(String.format("Total Students: %d\n", totalStudents));
            sb.append(String.format("Average GPA: %.2f\n", averageGPA));
            sb.append(String.format("Highest GPA: %.2f\n", highestGPA));
            sb.append(String.format("Lowest GPA: %.2f\n", lowestGPA));
            sb.append(String.format("Median GPA: %.2f\n", medianGPA));
            sb.append(String.format("Std Deviation: %.2f\n", standardDeviation));
            sb.append("────────────────────────────────\n");
            sb.append(String.format("Dean's List: %d (%.1f%%)\n", 
                deansListCount, (deansListCount * 100.0 / totalStudents)));
            sb.append(String.format("Honor Roll: %d (%.1f%%)\n", 
                honorRollCount, (honorRollCount * 100.0 / totalStudents)));
            sb.append(String.format("At Risk: %d (%.1f%%)\n", 
                failingCount, (failingCount * 100.0 / totalStudents)));
            return sb.toString();
        }
    }
    
    /**
     * Calculate class statistics
     */
    public static ClassStatistics calculateStatistics(ArrayList<Grade> grades) {
        ClassStatistics stats = new ClassStatistics();
        
        if (grades.isEmpty()) {
            return stats;
        }
        
        stats.totalStudents = grades.size();
        double total = 0;
        double highest = grades.get(0).getGpa();
        double lowest = grades.get(0).getGpa();
        
        // Calculate totals
        for (Grade g : grades) {
            double gpa = g.getGpa();
            total += gpa;
            
            if (gpa > highest) highest = gpa;
            if (gpa < lowest) lowest = gpa;
            
            if (GradeConverter.isDeansList(gpa)) stats.deansListCount++;
            else if (GradeConverter.isHonorRoll(gpa)) stats.honorRollCount++;
            if (gpa < 50.0) stats.failingCount++;
        }
        
        stats.averageGPA = total / stats.totalStudents;
        stats.highestGPA = highest;
        stats.lowestGPA = lowest;
        
        // Calculate median
        ArrayList<Grade> sorted = SortingAlgorithms.sortByGPA(grades);
        int middle = sorted.size() / 2;
        if (sorted.size() % 2 == 0) {
            stats.medianGPA = (sorted.get(middle - 1).getGpa() + sorted.get(middle).getGpa()) / 2.0;
        } else {
            stats.medianGPA = sorted.get(middle).getGpa();
        }
        
        // Calculate standard deviation
        double sumSquaredDiff = 0;
        for (Grade g : grades) {
            double diff = g.getGpa() - stats.averageGPA;
            sumSquaredDiff += diff * diff;
        }
        stats.standardDeviation = Math.sqrt(sumSquaredDiff / stats.totalStudents);
        
        return stats;
    }
    
    /**
     * Get grade distribution
     */
    public static Map<String, Integer> getGradeDistribution(ArrayList<Grade> grades) {
        Map<String, Integer> distribution = new HashMap<String, Integer>();
        
        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);
        
        for (Grade g : grades) {
            String letter = GradeConverter.getLetterGrade(g.getGpa());
            String category = String.valueOf(letter.charAt(0));
            distribution.put(category, distribution.get(category) + 1);
        }
        
        return distribution;
    }
    
    /**
     * Identify at-risk students (GPA < 60)
     */
    public static ArrayList<Grade> getAtRiskStudents(ArrayList<Grade> grades) {
        ArrayList<Grade> atRisk = new ArrayList<Grade>();
        
        for (Grade g : grades) {
            if (g.getGpa() < 60.0) {
                atRisk.add(g);
            }
        }
        
        return atRisk;
    }
    
    /**
     * Get top performers (Dean's List)
     */
    public static ArrayList<Grade> getTopPerformers(ArrayList<Grade> grades) {
        ArrayList<Grade> topPerformers = new ArrayList<Grade>();
        
        for (Grade g : grades) {
            if (GradeConverter.isDeansList(g.getGpa())) {
                topPerformers.add(g);
            }
        }
        
        return SortingAlgorithms.sortByGPA(topPerformers);
    }
    
    /**
     * Analyze course difficulty
     */
    public static class CourseAnalysis {
        public String courseName;
        public double averageScore;
        public double highestScore;
        public double lowestScore;
        public int failCount;
        
        public String getDifficulty() {
            if (averageScore >= 85) return "Easy";
            else if (averageScore >= 70) return "Moderate";
            else if (averageScore >= 60) return "Challenging";
            else return "Very Difficult";
        }
    }
    
    /**
     * Analyze individual course performance
     */
    public static CourseAnalysis analyzeCourse(ArrayList<Grade> grades, String courseField) {
        CourseAnalysis analysis = new CourseAnalysis();
        analysis.courseName = courseField;
        
        if (grades.isEmpty()) return analysis;
        
        double total = 0;
        double highest = 0;
        double lowest = 100;
        int failCount = 0;
        
        for (Grade g : grades) {
            double score = 0;
            
            // Get score based on course field
            if (courseField.equals("Information Systems")) {
                score = g.getInformationSystems();
            } else if (courseField.equals("OOP2")) {
                score = g.getOop2();
            } else if (courseField.equals("Data Models")) {
                score = g.getDataModels();
            } else if (courseField.equals("Computer Networks")) {
                score = g.getComputerNetworks();
            }
            
            total += score;
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
            if (score < 50) failCount++;
        }
        
        analysis.averageScore = total / grades.size();
        analysis.highestScore = highest;
        analysis.lowestScore = lowest;
        analysis.failCount = failCount;
        
        return analysis;
    }
    
    /**
     * Generate performance report for a student
     */
    public static String generateStudentReport(Grade grade, Student student) {
        StringBuilder report = new StringBuilder();
        
        report.append("══════════════════════════════════════\n");
        report.append("    STUDENT PERFORMANCE REPORT\n");
        report.append("══════════════════════════════════════\n\n");
        
        report.append("Student ID: ").append(student.getId()).append("\n");
        report.append("Name: ").append(student.getFirstName())
              .append(" ").append(student.getLastName()).append("\n");
        report.append("Email: ").append(student.getEmail()).append("\n\n");
        
        report.append("──────────────────────────────────────\n");
        report.append("COURSE GRADES\n");
        report.append("──────────────────────────────────────\n");
        
        report.append(String.format("Information Systems:  %.2f (%s)\n", 
            grade.getInformationSystems(), 
            GradeConverter.getLetterGrade(grade.getInformationSystems())));
        
        report.append(String.format("OOP2:                 %.2f (%s)\n", 
            grade.getOop2(), 
            GradeConverter.getLetterGrade(grade.getOop2())));
        
        report.append(String.format("Data Models:          %.2f (%s)\n", 
            grade.getDataModels(), 
            GradeConverter.getLetterGrade(grade.getDataModels())));
        
        report.append(String.format("Computer Networks:    %.2f (%s)\n", 
            grade.getComputerNetworks(), 
            GradeConverter.getLetterGrade(grade.getComputerNetworks())));
        
        report.append("──────────────────────────────────────\n");
        report.append(String.format("Overall GPA:          %.2f (%s)\n", 
            grade.getGpa(), 
            GradeConverter.getLetterGrade(grade.getGpa())));
        
        report.append("Academic Standing:    ")
              .append(GradeConverter.getAcademicStanding(grade.getGpa())).append("\n\n");
        
        // Performance analysis
        report.append("──────────────────────────────────────\n");
        report.append("PERFORMANCE ANALYSIS\n");
        report.append("──────────────────────────────────────\n");
        
        if (GradeConverter.isDeansList(grade.getGpa())) {
            report.append("✓ Dean's List - Outstanding Performance!\n");
        } else if (GradeConverter.isHonorRoll(grade.getGpa())) {
            report.append("✓ Honor Roll - Excellent Work!\n");
        }
        
        // Find strongest and weakest courses
        double[] scores = {
            grade.getInformationSystems(),
            grade.getOop2(),
            grade.getDataModels(),
            grade.getComputerNetworks()
        };
        String[] courses = {"Information Systems", "OOP2", "Data Models", "Computer Networks"};
        
        double highest = scores[0];
        double lowest = scores[0];
        int highestIndex = 0;
        int lowestIndex = 0;
        
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
                highestIndex = i;
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
                lowestIndex = i;
            }
        }
        
        report.append("\nStrongest Course: ").append(courses[highestIndex])
              .append(" (").append(String.format("%.2f", highest)).append(")\n");
        
        report.append("Needs Improvement: ").append(courses[lowestIndex])
              .append(" (").append(String.format("%.2f", lowest)).append(")\n");
        
        // Recommendations
        report.append("\n──────────────────────────────────────\n");
        report.append("RECOMMENDATIONS\n");
        report.append("──────────────────────────────────────\n");
        
        if (grade.getGpa() >= 90) {
            report.append("• Maintain excellent performance\n");
            report.append("• Consider advanced courses\n");
            report.append("• Explore leadership opportunities\n");
        } else if (grade.getGpa() >= 70) {
            report.append("• Keep up the good work\n");
            report.append("• Focus on weaker subjects\n");
            report.append("• Aim for Honor Roll next semester\n");
        } else if (grade.getGpa() >= 50) {
            report.append("• Seek additional help for struggling courses\n");
            report.append("• Attend study groups\n");
            report.append("• Meet with academic advisor\n");
        } else {
            report.append("• URGENT: Academic intervention needed\n");
            report.append("• Schedule meeting with counselor\n");
            report.append("• Consider tutoring services\n");
        }
        
        report.append("\n══════════════════════════════════════\n");
        
        return report.toString();
    }
}

