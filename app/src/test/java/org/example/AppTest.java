package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  @Test
    void testAddAndAll() {
        TodoList list = new TodoList();
        list.add("Buy milk");
        list.add("Buy eggs");

        assertEquals(2, list.getTaskCount(), "Should have 2 tasks in the list");
    }

    @Test
    void testCompleteTask() {
        TodoList list = new TodoList();
        list.add("Buy milk");
        list.add("Buy eggs");

        list.complete("Buy eggs");

        assertTrue(list.isTaskComplete("Buy eggs"), "Buy eggs should be marked complete");
        assertFalse(list.isTaskComplete("Buy milk"), "Buy milk should still be incomplete");
    }

    @Test
    void testClear() {
        TodoList list = new TodoList();
        list.add("Task 1");
        list.add("Task 2");

        list.clear();

        assertEquals(0, list.getTaskCount(), "After clear, list should be empty");
    }
}
