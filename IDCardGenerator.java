package datamodelsproject;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.io.File;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * ID Card Generator - Creates professional student ID cards
 */
public class IDCardGenerator {
    
    private static final float CARD_WIDTH = 340f; // 3.375 inches * 72 = 243pt, scaled up
    private static final float CARD_HEIGHT = 215f; // 2.125 inches * 72 = 153pt, scaled up
    
    /**
     * Generate ID Card PDF for a student
     */
    public static void generateIDCard(Student student, String photoPath) {
        try {
            // Create ID Card object with algorithms
            IDCard idCard = new IDCard(student);
            idCard.setPhotoPath(photoPath);
            
            // File chooser
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Student ID Card");
            fileChooser.setSelectedFile(new File("ID_Card_" + student.getId() + ".pdf"));
            FileNameExtensionFilter filter = new FileNameExtensionFilter("PDF Files", "pdf");
            fileChooser.setFileFilter(filter);
            
            int userSelection = fileChooser.showSaveDialog(null);
            
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String filePath = fileToSave.getAbsolutePath();
                
                if (!filePath.toLowerCase().endsWith(".pdf")) {
                    filePath += ".pdf";
                }
                
                // Create PDF
                createIDCardPDF(idCard, filePath);
                
                JOptionPane.showMessageDialog(null, 
                    "ID Card generated successfully!\n\n" +
                    "Card Number: " + idCard.getFormattedCardNumber() + "\n" +
                    "Security Code: " + idCard.getSecurityCode() + "\n" +
                    "Valid Until: " + idCard.getExpiryDate() + "\n\n" +
                    "Saved to: " + filePath,
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Error generating ID card: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Create the actual ID card PDF
     */
    private static void createIDCardPDF(IDCard idCard, String filePath) throws Exception {
        Document document = new Document(new Rectangle(CARD_WIDTH, CARD_HEIGHT));
        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();
        
        // Create main table for card layout
        PdfPTable cardTable = new PdfPTable(2);
        cardTable.setWidthPercentage(100);
        cardTable.setWidths(new float[]{1f, 2f});
        
        // LEFT SIDE - Photo and QR Code
        PdfPTable leftTable = new PdfPTable(1);
        leftTable.setWidthPercentage(100);
        
        // Add photo
        try {
            if (idCard.getPhotoPath() != null && !idCard.getPhotoPath().isEmpty()) {
                Image photo = Image.getInstance(idCard.getPhotoPath());
                photo.scaleToFit(90f, 90f);
                PdfPCell photoCell = new PdfPCell(photo);
                photoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                photoCell.setBorder(Rectangle.BOX);
                photoCell.setPadding(5);
                leftTable.addCell(photoCell);
            } else {
                // Placeholder for photo
                PdfPCell photoPlaceholder = new PdfPCell(new Phrase("No Photo", 
                    new Font(Font.FontFamily.HELVETICA, 8)));
                photoPlaceholder.setFixedHeight(90f);
                photoPlaceholder.setHorizontalAlignment(Element.ALIGN_CENTER);
                photoPlaceholder.setVerticalAlignment(Element.ALIGN_MIDDLE);
                photoPlaceholder.setBorder(Rectangle.BOX);
                leftTable.addCell(photoPlaceholder);
            }
        } catch (Exception e) {
            // Photo not found, add placeholder
            PdfPCell photoPlaceholder = new PdfPCell(new Phrase("Photo\nUnavailable", 
                new Font(Font.FontFamily.HELVETICA, 8)));
            photoPlaceholder.setFixedHeight(90f);
            photoPlaceholder.setHorizontalAlignment(Element.ALIGN_CENTER);
            photoPlaceholder.setVerticalAlignment(Element.ALIGN_MIDDLE);
            leftTable.addCell(photoPlaceholder);
        }
        
        // Add QR Code placeholder (you can use ZXing library for actual QR codes)
        PdfPCell qrCell = new PdfPCell(new Phrase("QR CODE\n" + idCard.getStudentId(), 
            new Font(Font.FontFamily.COURIER, 7)));
        qrCell.setFixedHeight(60f);
        qrCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        qrCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        qrCell.setBorder(Rectangle.BOX);
        leftTable.addCell(qrCell);
        
        PdfPCell leftCell = new PdfPCell(leftTable);
        leftCell.setBorder(Rectangle.NO_BORDER);
        cardTable.addCell(leftCell);
        
        // RIGHT SIDE - Student Information
        PdfPTable rightTable = new PdfPTable(1);
        rightTable.setWidthPercentage(100);
        
        // University header
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
        PdfPCell headerCell = new PdfPCell(new Phrase("UNIVERSITY ID CARD", headerFont));
        headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        headerCell.setBorder(Rectangle.NO_BORDER);
        headerCell.setPaddingBottom(8);
        headerCell.setBackgroundColor(new BaseColor(41, 128, 185));
        Paragraph headerPara = new Paragraph("UNIVERSITY ID CARD", 
            new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.WHITE));
        headerPara.setAlignment(Element.ALIGN_CENTER);
        PdfPCell header = new PdfPCell(headerPara);
        header.setBorder(Rectangle.NO_BORDER);
        header.setPadding(5);
        header.setBackgroundColor(new BaseColor(41, 128, 185));
        rightTable.addCell(header);
        
        // Student details
        Font labelFont = new Font(Font.FontFamily.HELVETICA, 7, Font.BOLD);
        Font valueFont = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL);
        
        rightTable.addCell(createInfoCell("Student ID:", String.valueOf(idCard.getStudentId()), 
            labelFont, valueFont));
        rightTable.addCell(createInfoCell("Name:", 
            idCard.getFirstName() + " " + idCard.getLastName(), labelFont, valueFont));
        rightTable.addCell(createInfoCell("Card No:", 
            idCard.getFormattedCardNumber(), labelFont, valueFont));
        rightTable.addCell(createInfoCell("Security:", 
            idCard.getSecurityCode(), labelFont, valueFont));
        
        // Dates
        PdfPTable dateTable = new PdfPTable(2);
        dateTable.setWidthPercentage(100);
        dateTable.addCell(createSmallInfoCell("Issue:", idCard.getIssueDate(), labelFont, valueFont));
        dateTable.addCell(createSmallInfoCell("Expiry:", idCard.getExpiryDate(), labelFont, valueFont));
        
        PdfPCell dateCell = new PdfPCell(dateTable);
        dateCell.setBorder(Rectangle.NO_BORDER);
        dateCell.setPadding(2);
        rightTable.addCell(dateCell);
        
        // Barcode
        Font barcodeFont = new Font(Font.FontFamily.COURIER, 8, Font.BOLD);
        PdfPCell barcodeCell = new PdfPCell(new Phrase(idCard.getBarcodeNumber(), barcodeFont));
        barcodeCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        barcodeCell.setBorder(Rectangle.TOP);
        barcodeCell.setPaddingTop(8);
        rightTable.addCell(barcodeCell);
        
        PdfPCell rightCell = new PdfPCell(rightTable);
        rightCell.setBorder(Rectangle.NO_BORDER);
        cardTable.addCell(rightCell);
        
        // Add border to entire card
        PdfPCell cardCell = new PdfPCell(cardTable);
        cardCell.setBorder(Rectangle.BOX);
        cardCell.setBorderWidth(2);
        cardCell.setBorderColor(new BaseColor(41, 128, 185));
        cardCell.setPadding(10);
        
        PdfPTable outerTable = new PdfPTable(1);
        outerTable.setWidthPercentage(95);
        outerTable.addCell(cardCell);
        
        document.add(outerTable);
        
        // Add validation info at bottom
        Paragraph validation = new Paragraph("\n\nCard Validation: " + 
            (idCard.isValid() ? "VALID ✓" : "INVALID ✗"),
            new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC));
        validation.setAlignment(Element.ALIGN_CENTER);
        document.add(validation);
        
        document.close();
    }
    
    /**
     * Helper method to create info cells
     */
    private static PdfPCell createInfoCell(String label, String value, Font labelFont, Font valueFont) {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + " ", labelFont));
        p.add(new Chunk(value, valueFont));
        
        PdfPCell cell = new PdfPCell(p);
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPaddingLeft(5);
        cell.setPaddingTop(2);
        cell.setPaddingBottom(2);
        return cell;
    }
    
    /**
     * Helper method for small info cells (dates)
     */
    private static PdfPCell createSmallInfoCell(String label, String value, Font labelFont, Font valueFont) {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + "\n", new Font(Font.FontFamily.HELVETICA, 6, Font.BOLD)));
        p.add(new Chunk(value, new Font(Font.FontFamily.HELVETICA, 8)));
        
        PdfPCell cell = new PdfPCell(p);
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPaddingLeft(5);
        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        return cell;
    }
    
    /**
     * Generate ID cards for multiple students
     */
    public static void generateBulkIDCards(java.util.ArrayList<Student> students) {
        int successCount = 0;
        
        // Choose directory
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        fileChooser.setDialogTitle("Select Folder to Save ID Cards");
        
        int result = fileChooser.showSaveDialog(null);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            File directory = fileChooser.getSelectedFile();
            
            for (Student student : students) {
                try {
                    IDCard idCard = new IDCard(student);
                    String filePath = directory.getAbsolutePath() + File.separator + 
                                    "ID_Card_" + student.getId() + ".pdf";
                    createIDCardPDF(idCard, filePath);
                    successCount++;
                } catch (Exception e) {
                    System.err.println("Error generating card for student " + 
                                     student.getId() + ": " + e.getMessage());
                }
            }
            
            JOptionPane.showMessageDialog(null, 
                "Generated " + successCount + " of " + students.size() + " ID cards!\n" +
                "Saved to: " + directory.getAbsolutePath(),
                "Bulk Generation Complete",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

