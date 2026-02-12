package datamodelsproject;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class PDFExporter {
    
    // Export Grades to PDF
    public static void exportGradesToPDF(ArrayList<Grade> grades, ArrayList<Student> students) {
        try {
            // File chooser to select save location
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Grades Report");
            fileChooser.setSelectedFile(new File("Grades_Report.pdf"));
            FileNameExtensionFilter filter = new FileNameExtensionFilter("PDF Files", "pdf");
            fileChooser.setFileFilter(filter);
            
            int userSelection = fileChooser.showSaveDialog(null);
            
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String filePath = fileToSave.getAbsolutePath();
                
                // Ensure .pdf extension
                if (!filePath.toLowerCase().endsWith(".pdf")) {
                    filePath += ".pdf";
                }
                
                // Create PDF document
                Document document = new Document(PageSize.A4);
                PdfWriter.getInstance(document, new FileOutputStream(filePath));
                document.open();
                
                // Add title
                Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
                Paragraph title = new Paragraph("Student Grades Report", titleFont);
                title.setAlignment(Element.ALIGN_CENTER);
                title.setSpacingAfter(20);
                document.add(title);
                
                // Add date
                Font dateFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
                Paragraph date = new Paragraph("Generated: " + new java.util.Date().toString(), dateFont);
                date.setAlignment(Element.ALIGN_RIGHT);
                date.setSpacingAfter(20);
                document.add(date);
                
                // Create table
                PdfPTable table = new PdfPTable(7); // 7 columns
                table.setWidthPercentage(100);
                table.setSpacingBefore(10f);
                table.setSpacingAfter(10f);
                
                // Set column widths
                float[] columnWidths = {1f, 2f, 1.5f, 1.5f, 1.5f, 1.5f, 1f};
                table.setWidths(columnWidths);
                
                // Add table headers
                Font headerFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
                String[] headers = {"Student ID", "Student Name", "Info Systems", "OOP2", "Data Models", "Comp Networks", "GPA"};
                
                for (String header : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
                    cell.setBackgroundColor(BaseColor.DARK_GRAY);
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setPadding(5);
                    table.addCell(cell);
                }
                
                // Add data rows
                Font cellFont = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL);
                for (Grade grade : grades) {
                    // Find student name
                    String studentName = "Unknown";
                    for (Student student : students) {
                        if (student.getId() == grade.getStudentId()) {
                            studentName = student.getFirstName() + " " + student.getLastName();
                            break;
                        }
                    }
                    
                    // Add cells
                    addCell(table, String.valueOf(grade.getStudentId()), cellFont, Element.ALIGN_CENTER);
                    addCell(table, studentName, cellFont, Element.ALIGN_LEFT);
                    addCell(table, String.format("%.2f", grade.getInformationSystems()), cellFont, Element.ALIGN_CENTER);
                    addCell(table, String.format("%.2f", grade.getOop2()), cellFont, Element.ALIGN_CENTER);
                    addCell(table, String.format("%.2f", grade.getDataModels()), cellFont, Element.ALIGN_CENTER);
                    addCell(table, String.format("%.2f", grade.getComputerNetworks()), cellFont, Element.ALIGN_CENTER);
                    
                    // Highlight GPA cell based on value
                    PdfPCell gpaCell = new PdfPCell(new Phrase(String.format("%.2f", grade.getGpa()), cellFont));
                    gpaCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    gpaCell.setPadding(5);
                    
                    if (grade.getGpa() >= 75) {
                        gpaCell.setBackgroundColor(new BaseColor(200, 255, 200)); // Light green
                    } else if (grade.getGpa() >= 50) {
                        gpaCell.setBackgroundColor(new BaseColor(255, 255, 200)); // Light yellow
                    } else {
                        gpaCell.setBackgroundColor(new BaseColor(255, 200, 200)); // Light red
                    }
                    
                    table.addCell(gpaCell);
                }
                
                document.add(table);
                
                // Add statistics
                if (!grades.isEmpty()) {
                    double totalGPA = 0;
                    double highestGPA = grades.get(0).getGpa();
                    double lowestGPA = grades.get(0).getGpa();
                    
                    for (Grade g : grades) {
                        totalGPA += g.getGpa();
                        if (g.getGpa() > highestGPA) highestGPA = g.getGpa();
                        if (g.getGpa() < lowestGPA) lowestGPA = g.getGpa();
                    }
                    
                    double averageGPA = totalGPA / grades.size();
                    
                    Paragraph stats = new Paragraph("\n\nStatistics:", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
                    document.add(stats);
                    
                    Paragraph statsDetails = new Paragraph(
                        "Total Students: " + grades.size() + "\n" +
                        "Average GPA: " + String.format("%.2f", averageGPA) + "\n" +
                        "Highest GPA: " + String.format("%.2f", highestGPA) + "\n" +
                        "Lowest GPA: " + String.format("%.2f", lowestGPA),
                        new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL)
                    );
                    document.add(statsDetails);
                }
                
                document.close();
                
                JOptionPane.showMessageDialog(null, 
                    "PDF exported successfully!\nSaved to: " + filePath, 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Error exporting to PDF: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // Export Courses to PDF
    public static void exportCoursesToPDF(ArrayList<Course> courses) {
        try {
            // File chooser to select save location
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Courses Report");
            fileChooser.setSelectedFile(new File("Courses_Report.pdf"));
            FileNameExtensionFilter filter = new FileNameExtensionFilter("PDF Files", "pdf");
            fileChooser.setFileFilter(filter);
            
            int userSelection = fileChooser.showSaveDialog(null);
            
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String filePath = fileToSave.getAbsolutePath();
                
                // Ensure .pdf extension
                if (!filePath.toLowerCase().endsWith(".pdf")) {
                    filePath += ".pdf";
                }
                
                // Create PDF document
                Document document = new Document(PageSize.A4);
                PdfWriter.getInstance(document, new FileOutputStream(filePath));
                document.open();
                
                // Add title
                Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
                Paragraph title = new Paragraph("Course Catalog", titleFont);
                title.setAlignment(Element.ALIGN_CENTER);
                title.setSpacingAfter(20);
                document.add(title);
                
                // Add date
                Font dateFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
                Paragraph date = new Paragraph("Generated: " + new java.util.Date().toString(), dateFont);
                date.setAlignment(Element.ALIGN_RIGHT);
                date.setSpacingAfter(20);
                document.add(date);
                
                // Create table
                PdfPTable table = new PdfPTable(4); // 4 columns
                table.setWidthPercentage(100);
                table.setSpacingBefore(10f);
                table.setSpacingAfter(10f);
                
                // Set column widths
                float[] columnWidths = {1.5f, 3f, 1f, 4f};
                table.setWidths(columnWidths);
                
                // Add table headers
                Font headerFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.WHITE);
                String[] headers = {"Code", "Course Name", "Credits", "Description"};
                
                for (String header : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
                    cell.setBackgroundColor(BaseColor.DARK_GRAY);
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setPadding(5);
                    table.addCell(cell);
                }
                
                // Add data rows
                Font cellFont = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL);
                int totalCredits = 0;
                
                for (Course course : courses) {
                    addCell(table, course.getCode(), cellFont, Element.ALIGN_CENTER);
                    addCell(table, course.getCourseName(), cellFont, Element.ALIGN_LEFT);
                    addCell(table, String.valueOf(course.getCredits()), cellFont, Element.ALIGN_CENTER);
                    addCell(table, course.getDescription(), cellFont, Element.ALIGN_LEFT);
                    
                    totalCredits += course.getCredits();
                }
                
                document.add(table);
                
                // Add summary
                if (!courses.isEmpty()) {
                    Paragraph summary = new Paragraph("\n\nSummary:", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
                    document.add(summary);
                    
                    Paragraph summaryDetails = new Paragraph(
                        "Total Courses: " + courses.size() + "\n" +
                        "Total Credits: " + totalCredits,
                        new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL)
                    );
                    document.add(summaryDetails);
                }
                
                document.close();
                
                JOptionPane.showMessageDialog(null, 
                    "PDF exported successfully!\nSaved to: " + filePath, 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Error exporting to PDF: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // Helper method to add cells to table
    private static void addCell(PdfPTable table, String text, Font font, int alignment) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(alignment);
        cell.setPadding(5);
        table.addCell(cell);
    }
}

