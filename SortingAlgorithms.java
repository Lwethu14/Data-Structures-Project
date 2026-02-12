package datamodelsproject;

import java.util.ArrayList;

public class SortingAlgorithms {
    
    // Bubble Sort by Name
    public static ArrayList<Student> bubbleSortByName(ArrayList<Student> students) {
        ArrayList<Student> sorted = new ArrayList<Student>(students);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                String name1 = sorted.get(j).getFirstName() + " " + sorted.get(j).getLastName();
                String name2 = sorted.get(j + 1).getFirstName() + " " + sorted.get(j + 1).getLastName();
                if (name1.compareToIgnoreCase(name2) > 0) {
                    Student temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }
    
    // Quick Sort by Name
    public static ArrayList<Student> quickSortByName(ArrayList<Student> students) {
        ArrayList<Student> sorted = new ArrayList<Student>(students);
        quickSortHelper(sorted, 0, sorted.size() - 1);
        return sorted;
    }
    
    private static void quickSortHelper(ArrayList<Student> arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }
    
    private static int partition(ArrayList<Student> arr, int low, int high) {
        String pivot = arr.get(high).getFirstName() + " " + arr.get(high).getLastName();
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            String current = arr.get(j).getFirstName() + " " + arr.get(j).getLastName();
            if (current.compareToIgnoreCase(pivot) < 0) {
                i++;
                Student temp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, temp);
            }
        }
        
        Student temp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, temp);
        
        return i + 1;
    }
    
    // Selection Sort by Name
    public static ArrayList<Student> selectionSortByName(ArrayList<Student> students) {
        ArrayList<Student> sorted = new ArrayList<Student>(students);
        int n = sorted.size();
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                String name1 = sorted.get(minIdx).getFirstName() + " " + sorted.get(minIdx).getLastName();
                String name2 = sorted.get(j).getFirstName() + " " + sorted.get(j).getLastName();
                if (name2.compareToIgnoreCase(name1) < 0) {
                    minIdx = j;
                }
            }
            Student temp = sorted.get(minIdx);
            sorted.set(minIdx, sorted.get(i));
            sorted.set(i, temp);
        }
        return sorted;
    }
    
    // Insertion Sort by ID by Samkele
    public static ArrayList<Student> insertionSortById(ArrayList<Student> students) {
        ArrayList<Student> sorted = new ArrayList<Student>(students);
        int n = sorted.size();
        
        for (int i = 1; i < n; i++) {
            Student key = sorted.get(i);
            int j = i - 1;
            
            while (j >= 0 && sorted.get(j).getId() > key.getId()) {
                sorted.set(j + 1, sorted.get(j));
                j = j - 1;
            }
            sorted.set(j + 1, key);
        }
        return sorted;
    }
    
    // Sort Grades by GPA
    public static ArrayList<Grade> sortByGPA(ArrayList<Grade> grades) {
        ArrayList<Grade> sorted = new ArrayList<Grade>(grades);
        int n = sorted.size();
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted.get(j).getGpa() < sorted.get(j + 1).getGpa()) {
                    Grade temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }
}

