package fr.esir.omd.ci;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Contrôleur de la fenêtre principale ({@code TaskView.fxml}) : récupère la
 * saisie de l'utilisateur et enregistre la tâche au format choisi.
 */
public class TaskController {

    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

    @FXML
    private TextField titleField;

    @FXML
    private TextArea descriptionField;

    @FXML
    private Button saveJsonButton;

    @FXML
    private Button saveCsvButton;

    @FXML
    private Button savePdfButton;

    private TaskManager manager;
    private FileHandler fileHandler;

    /**
     * Crée le contrôleur avec un gestionnaire de tâches et un gestionnaire de
     * fichiers.
     */
    public TaskController() {
        manager = new TaskManager();
        fileHandler = new FileHandler();
    }

    /**
     * Initialise les boutons : appelée automatiquement par JavaFX après le
     * chargement du FXML.
     */
    public void initialize() {
        saveJsonButton.setOnAction(e -> saveTask("json"));
        saveCsvButton.setOnAction(e -> saveTask("csv"));
        savePdfButton.setOnAction(e -> saveTask("pdf"));
    }

    /**
     * Crée une tâche à partir des champs saisis puis l'enregistre au format
     * demandé. Rien n'est fait si le titre ou la description est vide.
     *
     * @param format le format de sortie : {@code "json"}, {@code "csv"} ou
     *     {@code "pdf"}
     */
    private void saveTask(String format) {
        String title = titleField.getText();
        String description = descriptionField.getText();

        if (title.isEmpty() || description.isEmpty()) {
            logger.warn("Les champs Titre et Description doivent être remplis.");
            return;
        }

        Task task = new Task(title, description, false);
        manager.addTask(task);

        try {
            switch (format) {
                case "json":
                    fileHandler.saveAsJson(manager.getTasks(), "tasks.json");
                    break;

                case "csv":
                    fileHandler.saveAsCsv(manager.getTasks(), "tasks.csv");
                    break;

                case "pdf":
                    fileHandler.generatePdf(manager.getTasks(), "tasks.pdf");
                    break;

                default:
                    logger.error("Format non supporté : {}", format);
            }
        } catch (Exception e) {
            logger.error("Échec de l'enregistrement au format {}", format, e);
        }
    }
}