package fr.esir.omd.ci;

/**
 * Une tâche à accomplir, avec un titre, une description et un état
 * (terminée ou non).
 */
public class Task {
    private String title;
    private String description;
    private boolean completed;

    /**
     * Crée une tâche.
     *
     * @param title titre de la tâche
     * @param description description détaillée de la tâche
     * @param completed {@code true} si la tâche est déjà terminée
     */
    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }
    
    /**
     * Retourne le titre de la tâche.
     *
     * @return le titre
     */
    public String getTitle() {
        return title;
    }

    /**
     * Modifie le titre de la tâche.
     *
     * @param title le nouveau titre
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retourne la description de la tâche.
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Modifie la description de la tâche.
     *
     * @param description la nouvelle description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Indique si la tâche est terminée.
     *
     * @return {@code true} si la tâche est terminée, {@code false} sinon
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Modifie l'état de la tâche.
     *
     * @param completed {@code true} pour marquer la tâche comme terminée
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

}
