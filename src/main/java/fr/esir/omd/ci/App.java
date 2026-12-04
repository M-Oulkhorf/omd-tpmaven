package fr.esir.omd.ci;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Application JavaFX de gestion de tâches : affiche la fenêtre décrite par
 * {@code TaskView.fxml}.
 */
public class App extends Application{
    /**
     * Point d'entrée de l'application : lance JavaFX.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main( String[] args ){
        launch(args);
    }

    /**
     * Construit et affiche la fenêtre principale.
     *
     * @param primaryStage la fenêtre principale fournie par JavaFX
     * @throws Exception si le fichier FXML ne peut pas être chargé
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/esir/omd/ci/TaskView.fxml"));
        primaryStage.setTitle("Liste de Tâches");
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.show();
    }
}
