package datamodelsproject;

import java.util.ArrayList;

public class SearchAlgorithms {
    
    // Binary Search for Student by ID (requires sorted array)
    public static Student binarySearchById(ArrayList<Student> students, int targetId) {
        // First sort by ID
        ArrayList<Student> sorted = SortingAlgorithms.insertionSortById(students);
        
        int left = 0;
        int right = sorted.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (sorted.get(mid).getId() == targetId) {
                return sorted.get(mid);
            }
            
            if (sorted.get(mid).getId() < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return null;
    }
    
    // Binary Search Tree Node for Grades
    static class GradeNode {
        int studentId;
        Grade grade;
        GradeNode left, right;
        
        public GradeNode(Grade grade) {
            this.studentId = grade.getStudentId();
            this.grade = grade;
            left = right = null;
        }
    }
    
    // Binary Search Tree for Grades
    public static class GradeBST {
        private GradeNode root;
        
        public GradeBST() {
            root = null;
        }
        
        public void insert(Grade grade) {
            root = insertRec(root, grade);
        }
        
        private GradeNode insertRec(GradeNode root, Grade grade) {
            if (root == null) {
                root = new GradeNode(grade);
                return root;
            }
            
            if (grade.getStudentId() < root.studentId) {
                root.left = insertRec(root.left, grade);
            } else if (grade.getStudentId() > root.studentId) {
                root.right = insertRec(root.right, grade);
            }
            
            return root;
        }
        
        public Grade search(int studentId) {
            return searchRec(root, studentId);
        }
        
        private Grade searchRec(GradeNode root, int studentId) {
            if (root == null || root.studentId == studentId) {
                return root != null ? root.grade : null;
            }
            
            if (studentId < root.studentId) {
                return searchRec(root.left, studentId);
            }
            
            return searchRec(root.right, studentId);
        }
        
        public void buildFromList(ArrayList<Grade> grades) {
            root = null;
            for (Grade grade : grades) {
                insert(grade);
            }
        }
    }
}

