package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gestionnaire de tâches : conserve en mémoire la liste des tâches saisies.
 */
public class TaskManager {
    private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

    private final List<Task> tasks;

    /**
     * Crée un gestionnaire contenant une liste de tâches vide.
     */
    public TaskManager() {
        tasks = new ArrayList<>();
        logger.debug("TaskManager créé");
    }

    /**
     * Ajoute une tâche à la liste.
     *
     * @param task la tâche à ajouter
     */
    public void addTask(Task task) {
        tasks.add(task);
        logger.info("Nouvelle tâche ajoutée {}", task.getTitle());
    }

    /**
     * Retourne la liste des tâches.
     *
     * @return la liste des tâches (jamais {@code null})
     */
    public List<Task> getTasks() {
        logger.debug("Récupération de la liste des {} tâches", tasks.size());
        return tasks;
    }
}