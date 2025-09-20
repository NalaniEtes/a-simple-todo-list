package org.example;
import java.util.ArrayList;

class TodoList {
  
    private class Task {
        String description;
        boolean isComplete;

        Task(String description) {
            this.description = description;
            this.isComplete = false;
        }
    }

    private ArrayList<Task> tasks;

    public TodoList() {
        tasks = new ArrayList<Task>();
    }

    public void add(String description) {
        if (description == null || description.trim().equals("")) {
            System.out.println("Cannot add an empty task.");
            return;
        }
        tasks.add(new Task(description));
        System.out.println("Added: " + description);
    }

    public void complete(String description) {
        boolean found = false;
        for (Task t : tasks) {
            if (t.description.equalsIgnoreCase(description)) {
                t.isComplete = true;
                System.out.println("Marked complete: " + description);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Task not found: " + description);
        }
    }

    public void all() {
        if (tasks.isEmpty()) {
            System.out.println("Your to-do list is empty.");
            return;
        }
        System.out.println("All Tasks:");
        for (Task t : tasks) {
            String status = t.isComplete ? "[Done]" : "[Not Done]";
            System.out.println(" - " + t.description + " " + status);
        }
    }

    public void complete() {
        boolean any = false;
        System.out.println("Completed Tasks:");
        for (Task t : tasks) {
            if (t.isComplete) {
                System.out.println(" - " + t.description);
                any = true;
            }
        }
        if (!any) {
            System.out.println(" (none)");
        }
    }

    public void incomplete() {
        boolean any = false;
        System.out.println("Incomplete Tasks:");
        for (Task t : tasks) {
            if (!t.isComplete) {
                System.out.println(" - " + t.description);
                any = true;
            }
        }
        if (!any) {
            System.out.println(" (none)");
        }
    }

    public void clear() {
        tasks.clear();
        System.out.println("Cleared all tasks.");
    }

    public int getTaskCount() {
       return tasks.size();
    }
    public boolean isTaskComplete(String description) {
      for (Task t : tasks) {
          if (t.description.equalsIgnoreCase(description)) {
              return t.isComplete;
          }
      }
      return false;
  }
}


public class App {
  public static void main(String[] args) {
    TodoList list = new TodoList();

        list.add("Buy milk");
        list.add("Buy eggs");
        list.add("Prepare a lesson for CSC 122");
        list.add("Sow beet seeds");

        list.complete("Buy eggs");

        list.all();        
        list.complete();   
        list.incomplete(); 

        list.clear(); 
        list.all();  
  }
}
