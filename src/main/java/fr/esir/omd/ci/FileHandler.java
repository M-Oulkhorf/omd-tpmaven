package fr.esir.omd.ci;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

/**
 * Enregistre une liste de tâches dans un fichier, au format JSON, CSV ou PDF.
 */
public class FileHandler {

    private static final Logger logger = LoggerFactory.getLogger(FileHandler.class);

    /**
     * Enregistre les tâches au format JSON (mise en forme lisible).
     *
     * @param tasks les tâches à enregistrer
     * @param filePath chemin du fichier JSON à créer
     * @throws IOException si le fichier ne peut pas être écrit
     */
    public void saveAsJson(List<Task> tasks, String filePath) throws IOException {
        logger.debug("Écriture de {} tâche(s) dans {}", tasks.size(), filePath);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(tasks, writer);
        }

        logger.info("Fichier {} écrit avec succès", filePath);
    }

    /**
     * Enregistre les tâches au format CSV, avec une ligne d'en-tête
     * ({@code Title, Description, Completed}).
     *
     * @param tasks les tâches à enregistrer
     * @param filePath chemin du fichier CSV à créer
     * @throws IOException si le fichier ne peut pas être écrit
     */
    public void saveAsCsv(List<Task> tasks, String filePath) throws IOException {
        logger.debug("Écriture de {} tâche(s) dans {}", tasks.size(), filePath);

        try (CSVPrinter printer = new CSVPrinter(
                new FileWriter(filePath),
                CSVFormat.DEFAULT.builder()
                        .setHeader("Title", "Description", "Completed")
                        .build())) {

            for (Task task : tasks) {
                printer.printRecord(task.getTitle(), task.getDescription(), task.isCompleted());
            }
        }

        logger.info("Fichier {} écrit avec succès", filePath);
    }

    /**
     * Génère un document PDF contenant les tâches (titre, description, état).
     *
     * @param tasks les tâches à enregistrer
     * @param filePath chemin du fichier PDF à créer
     * @throws DocumentException si le document PDF ne peut pas être construit
     * @throws IOException si le fichier ne peut pas être écrit
     */
    public void generatePdf(List<Task> tasks, String filePath) throws DocumentException, IOException {
        logger.debug("Écriture de {} tâche(s) dans {}", tasks.size(), filePath);

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        for (Task task : tasks) {
            document.add(new Paragraph("Title: " + task.getTitle()));
            document.add(new Paragraph("Description: " + task.getDescription()));
            document.add(new Paragraph("Completed: " + task.isCompleted()));
            document.add(new Paragraph("\n"));
        }

        document.close();

        logger.info("Fichier {} écrit avec succès", filePath);
    }
}
