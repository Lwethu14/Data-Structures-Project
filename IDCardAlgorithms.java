package datamodelsproject;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/**
 * Algorithms for ID Card Generation
 * Uses various algorithms for Data Models and Algorithms module
 */
public class IDCardAlgorithms {
    
    //finally Done
    
    /**
     * ALGORITHM 1: Generate Unique Card Number using Hash Function (SHA-256)
     * Combines student ID, name, and timestamp to create unique card number
     * @param studentId Student ID
     * @param firstName First name
     * @param lastName Last name
     * @return 16-digit card number
     */
    public static String generateCardNumber(int studentId, String firstName, String lastName) {
        try {
            // Combine student data with current timestamp for uniqueness
            String data = studentId + firstName + lastName + System.currentTimeMillis();
            
            // Apply SHA-256 hash algorithm
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes());
            
            // Convert hash to numeric string
            StringBuilder cardNumber = new StringBuilder();
            for (int i = 0; i < 8; i++) {
                // Take absolute value and convert to 2-digit number
                int num = Math.abs(hash[i]) % 100;
                cardNumber.append(String.format("%02d", num));
            }
            
            // Add checksum digit using Luhn algorithm
            String baseNumber = cardNumber.toString();
            int checksumDigit = calculateLuhnChecksum(baseNumber);
            
            return baseNumber.substring(0, 15) + checksumDigit;
            
        } catch (NoSuchAlgorithmException e) {
            // Fallback: generate random number
            return generateRandomCardNumber(studentId);
        }
    }
    
    /**
     * ALGORITHM 2: Luhn Algorithm (Mod 10) for Checksum Validation
     * Used in credit cards, ID cards for error detection
     * @param cardNumber Card number without checksum
     * @return Checksum digit (0-9)
     */
    public static int calculateLuhnChecksum(String cardNumber) {
        int sum = 0;
        boolean alternate = false;
        
        // Process digits from right to left
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));
            
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = (digit % 10) + 1; // Sum of digits
                }
            }
            
            sum += digit;
            alternate = !alternate;
        }
        
        // Calculate checksum digit
        return (10 - (sum % 10)) % 10;
    }
    
    /**
     * ALGORITHM 3: Validate Card Number using Luhn Algorithm
     * @param cardNumber Full 16-digit card number
     * @return true if valid, false otherwise
     */
    public static boolean validateCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() != 16) {
            return false;
        }
        
        String baseNumber = cardNumber.substring(0, 15);
        int providedChecksum = Character.getNumericValue(cardNumber.charAt(15));
        int calculatedChecksum = calculateLuhnChecksum(baseNumber);
        
        return providedChecksum == calculatedChecksum;
    }
    
    /**
     * ALGORITHM 4: Generate Barcode Number using Modified EAN-13 Algorithm
     * Creates a 13-digit barcode with checksum
     * @param studentId Student ID
     * @return 13-digit barcode string
     */
    public static String generateBarcodeNumber(int studentId) {
        // Format: 9020 (school code) + student ID (padded to 8 digits) + checksum
        String schoolCode = "9020";
        String paddedId = String.format("%08d", studentId);
        String baseBarcode = schoolCode + paddedId;
        
        // Calculate EAN-13 checksum
        int sum = 0;
        for (int i = 0; i < baseBarcode.length(); i++) {
            int digit = Character.getNumericValue(baseBarcode.charAt(i));
            // Multiply odd positions by 3, even by 1
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        
        int checksum = (10 - (sum % 10)) % 10;
        return baseBarcode + checksum;
    }
    
    /**
     * ALGORITHM 5: Generate Security Code using Hash + Modular Arithmetic
     * Creates a 6-digit security code
     * @param studentId Student ID
     * @param cardNumber Card number
     * @return 6-digit security code
     */
    public static String generateSecurityCode(int studentId, String cardNumber) {
        try {
            String data = studentId + cardNumber + "SECURE";
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] hash = digest.digest(data.getBytes());
            
            // Extract 6 digits using modular arithmetic
            long code = 0;
            for (int i = 0; i < 6; i++) {
                code = (code * 10) + (Math.abs(hash[i]) % 10);
            }
            
            return String.format("%06d", code % 1000000);
            
        } catch (NoSuchAlgorithmException e) {
            return String.format("%06d", new Random().nextInt(1000000));
        }
    }
    
    /**
     * ALGORITHM 6: Calculate Card Expiry Date
     * Uses date arithmetic - valid for 4 years from issue
     * @return Expiry date string in MM/YY format
     */
    public static String calculateExpiryDate() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.add(java.util.Calendar.YEAR, 4); // Valid for 4 years
        
        int month = calendar.get(java.util.Calendar.MONTH) + 1;
        int year = calendar.get(java.util.Calendar.YEAR) % 100; // Last 2 digits
        
        return String.format("%02d/%02d", month, year);
    }
    
    /**
     * ALGORITHM 7: Generate Issue Date
     * @return Issue date string in MM/YY format
     */
    public static String generateIssueDate() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        
        int month = calendar.get(java.util.Calendar.MONTH) + 1;
        int year = calendar.get(java.util.Calendar.YEAR) % 100;
        
        return String.format("%02d/%02d", month, year);
    }
    
    /**
     * ALGORITHM 8: Format Card Number with Spacing
     * Groups digits for better readability: XXXX-XXXX-XXXX-XXXX
     * @param cardNumber 16-digit card number
     * @return Formatted card number
     */
    public static String formatCardNumber(String cardNumber) {
        if (cardNumber.length() != 16) {
            return cardNumber;
        }
        
        StringBuilder formatted = new StringBuilder();
        for (int i = 0; i < cardNumber.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                formatted.append("-");
            }
            formatted.append(cardNumber.charAt(i));
        }
        
        return formatted.toString();
    }
    
    /**
     * Fallback method: Generate random card number
     */
    private static String generateRandomCardNumber(int studentId) {
        Random random = new Random(studentId + System.currentTimeMillis());
        StringBuilder cardNumber = new StringBuilder();
        
        for (int i = 0; i < 15; i++) {
            cardNumber.append(random.nextInt(10));
        }
        
        int checksum = calculateLuhnChecksum(cardNumber.toString());
        return cardNumber.toString() + checksum;
    }
    
    /**
     * ALGORITHM 9: Generate QR Code Data String
     * Creates structured data for QR code encoding
     * @param student Student object
     * @param cardNumber Card number
     * @return QR code data string
     */
    public static String generateQRCodeData(Student student, String cardNumber) {
        StringBuilder qrData = new StringBuilder();
        
        // Format: ID|NAME|CARD|EMAIL|CONTACT
        qrData.append("ID:").append(student.getId()).append("|");
        qrData.append("NAME:").append(student.getFirstName()).append(" ")
                .append(student.getLastName()).append("|");
        qrData.append("CARD:").append(cardNumber).append("|");
        qrData.append("EMAIL:").append(student.getEmail()).append("|");
        qrData.append("CONTACT:").append(student.getContact());

        return qrData.toString();
    }
}
