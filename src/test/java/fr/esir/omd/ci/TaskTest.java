package fr.esir.omd.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void constructeurInitialiseLesChamps() {
        Task task = new Task("Titre", "Description", false);
        assertEquals("Titre", task.getTitle());
        assertEquals("Description", task.getDescription());
        assertFalse(task.isCompleted());
    }

    @Test
    void setCompletedModifieLEtat() {
        Task task = new Task("T", "D", false);
        task.setCompleted(true);
        assertTrue(task.isCompleted());
    }
}