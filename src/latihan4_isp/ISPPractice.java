package latihan4_isp;

import latihan4_isp.good.*;
import java.util.ArrayList;
import java.util.List;

public class ISPPractice {
    public static void main(String[] args) {
        System.out.println("=== BAD PRACTICE: Melanggar ISP ===\n");

        // BAD PRACTICE TEST
        System.out.println("--- Testing PDF Document (Bad) ---");
        latihan4_isp.bad.Document pdfBad = new latihan4_isp.bad.PdfDocument("Contract.pdf");
        pdfBad.read();
        try { pdfBad.edit("New content"); } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Testing Image Document (Bad) ---");
        latihan4_isp.bad.Document imageBad = new latihan4_isp.bad.ImageDocument("Photo.jpg");
        imageBad.read();
        try { imageBad.print(); } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n=== GOOD PRACTICE: Mengikuti ISP ===\n");

        // GOOD PRACTICE TEST
        System.out.println("--- Testing PDF Document (Good) ---");
        PdfDocument goodPdf = new PdfDocument("Contract.pdf");
        goodPdf.read();
        goodPdf.print();
        // goodPdf.edit(); // COMPILE ERROR (TIDAK ADA METHOD)

        System.out.println("\n--- Testing Spreadsheet Document (Good) ---");
        SpreadsheetDocument spreadsheet = new SpreadsheetDocument("Budget.xlsx");
        spreadsheet.read();
        spreadsheet.edit("A1: 1000");
        spreadsheet.calculate("SUM(A1:A10)");

        System.out.println("\n--- Polymorphic Usage ---");
        List<Printable> printableDocuments = new ArrayList<>();
        printableDocuments.add(new PdfDocument("Doc.pdf"));
        printableDocuments.add(new WordDocument("Report.docx"));

        System.out.println("Printing all printable documents:");
        for (Printable doc : printableDocuments) {
            doc.print();
        }
    }
}