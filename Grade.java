package datamodelsproject;

public class Grade {
    private int id;
    private int studentId;
    private double informationSystems;
    private double oop2;
    private double dataModels;
    private double computerNetworks;
    private double gpa;
    
    public Grade() {
    }
    
    public Grade(int id, int studentId, double informationSystems, double oop2, 
                 double dataModels, double computerNetworks, double gpa) {
        this.id = id;
        this.studentId = studentId;
        this.informationSystems = informationSystems;
        this.oop2 = oop2;
        this.dataModels = dataModels;
        this.computerNetworks = computerNetworks;
        this.gpa = gpa;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public double getInformationSystems() {
        return informationSystems;
    }
    
    public void setInformationSystems(double informationSystems) {
        this.informationSystems = informationSystems;
    }
    
    public double getOop2() {
        return oop2;
    }
    
    public void setOop2(double oop2) {
        this.oop2 = oop2;
    }
    
    public double getDataModels() {
        return dataModels;
    }
    
    public void setDataModels(double dataModels) {
        this.dataModels = dataModels;
    }
    
    public double getComputerNetworks() {
        return computerNetworks;
    }
    
    public void setComputerNetworks(double computerNetworks) {
        this.computerNetworks = computerNetworks;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    
    public void calculateGPA() {
        this.gpa = (informationSystems + oop2 + dataModels + computerNetworks) / 4.0;
    }
}

