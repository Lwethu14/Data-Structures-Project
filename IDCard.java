package datamodelsproject;

/**
 * ID Card Model Class
 */
public class IDCard {
    private int studentId;
    private String cardNumber;
    private String barcodeNumber;
    private String securityCode;
    private String issueDate;
    private String expiryDate;
    private String qrCodeData;
    
    // Student information
    private String firstName;
    private String lastName;
    private String email;
    private String contact;
    private String photoPath;
    
    public IDCard() {
    }
    
    public IDCard(Student student) {
        this.studentId = student.getId();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();
        this.email = student.getEmail();
        this.contact = student.getContact();
        
        // Generate card details using algorithms
        generateCardDetails();
    }
    
    /**
     * Generate all card details using algorithms
     */
    public void generateCardDetails() {
        // Algorithm 1: Generate unique card number using hash
        this.cardNumber = IDCardAlgorithms.generateCardNumber(studentId, firstName, lastName);
        
        // Algorithm 4: Generate barcode using EAN-13
        this.barcodeNumber = IDCardAlgorithms.generateBarcodeNumber(studentId);
        
        // Algorithm 5: Generate security code
        this.securityCode = IDCardAlgorithms.generateSecurityCode(studentId, cardNumber);
        
        // Algorithm 6 & 7: Generate dates
        this.issueDate = IDCardAlgorithms.generateIssueDate();
        this.expiryDate = IDCardAlgorithms.calculateExpiryDate();
        
        // Algorithm 9: Generate QR code data
        Student tempStudent = new Student(studentId, firstName, lastName, email, contact);
        this.qrCodeData = IDCardAlgorithms.generateQRCodeData(tempStudent, cardNumber);
    }
    
    /**
     * Validate card number using Luhn algorithm
     */
    public boolean isValid() {
        return IDCardAlgorithms.validateCardNumber(cardNumber);
    }
    
    /**
     * Get formatted card number (XXXX-XXXX-XXXX-XXXX) like tinombolo teBar code
     */
    public String getFormattedCardNumber() {
        return IDCardAlgorithms.formatCardNumber(cardNumber);
    }
    
    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public String getCardNumber() {
        return cardNumber;
    }
    
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    public String getBarcodeNumber() {
        return barcodeNumber;
    }
    
    public void setBarcodeNumber(String barcodeNumber) {
        this.barcodeNumber = barcodeNumber;
    }
    
    public String getSecurityCode() {
        return securityCode;
    }
    
    public void setSecurityCode(String securityCode) {
        this.securityCode = securityCode;
    }
    
    public String getIssueDate() {
        return issueDate;
    }
    
    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }
    
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getQrCodeData() {
        return qrCodeData;
    }
    
    public void setQrCodeData(String qrCodeData) {
        this.qrCodeData = qrCodeData;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    public String getPhotoPath() {
        return photoPath;
    }
    
    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }
}

