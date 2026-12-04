package fr.esir.omd.ci;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class FileHandlerTest {

    private final FileHandler handler = new FileHandler();
    private final List<Task> tasks = List.of(new Task("T", "D", false));

    @Test
    void saveAsJsonEcritLeFichier(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("tasks.json");
        handler.saveAsJson(tasks, file.toString());
        assertTrue(Files.readString(file).contains("\"title\": \"T\""));
    }

    @Test
    void saveAsCsvEcritLEnteteEtLaLigne(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("tasks.csv");
        handler.saveAsCsv(tasks, file.toString());
        String content = Files.readString(file);
        assertTrue(content.contains("Title,Description,Completed"));
        assertTrue(content.contains("T,D,false"));
    }

    @Test
    void generatePdfCreeUnFichierNonVide(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("tasks.pdf");
        handler.generatePdf(tasks, file.toString());
        assertTrue(Files.size(file) > 0);
    }
}