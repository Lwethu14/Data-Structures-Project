package datamodelsproject;

public class Course {
    private String code;
    private String courseName;
    private int credits;
    private String description;
    
    public Course() {
    }
    
    public Course(String code, String courseName, int credits, String description) {
        this.code = code;
        this.courseName = courseName;
        this.credits = credits;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public void setCredits(int credits) {
        this.credits = credits;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}

