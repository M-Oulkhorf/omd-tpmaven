package fr.esir.omd.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TaskManagerTest {

    @Test
    void laListeEstVideAuDepart() {
        assertTrue(new TaskManager().getTasks().isEmpty());
    }

    @Test
    void addTaskAjouteLaTache() {
        TaskManager manager = new TaskManager();
        manager.addTask(new Task("A", "B", false));
        assertEquals(1, manager.getTasks().size());
    }
}
