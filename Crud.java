
import java.io.*;
import java.util.Scanner;

class Crud {
    private static final String filename = "tasks.txt";

    public static void main(String[] args) {

        System.out.println("\n\n                                   \r\n" + //
                "  mm      .mm,      ., .,     .mm  \r\n" + //
                " W\"\"[     ]P\"T[     ][ ][     ]P\"W \r\n" + //
                "]P        ][ ][     ][ ][     ][ ][\r\n" + //
                "][        ]WWW      ][ ][     ][ ][\r\n" + //
                "]b        ]['W,     ][ ][     ][ ][\r\n" + //
                " Wmm[     ][ ][     'WmW`     ]bmW \r\n" + //
                "  \"\"      '` '\"      '\"`      '\"\"  \r\n" + //
                "                                   \r\n" + //
                "                                   \n\n");
        // Defalt tasks array
        String[] tasks = loadTasksFromFile();
        menu(tasks);

    }

    public static void loopMenu(String[] tasks) {
        Scanner scn = new Scanner(System.in);
        System.out.print("\nDo you want to perform another operation? (y/n): ");
        char ch = scn.next().charAt(0);
        if (ch == 'y' || ch == 'Y') {
            menu(tasks);
        } else if (ch == 'n' || ch == 'N') {
            System.out.println("Exiting...");
            return;
        } else {
            System.out.println("Invalid choice! Please enter y or n.");
            loopMenu(tasks);
        }

    }

    public static void menu(String[] tasks) {
        Scanner scn = new Scanner(System.in);

        System.out.println("--------CRUD APPLICATION--------");
        System.out.println(
                "This is a simple console based CRUD application.\n1. Read all tasks\n2. Create a new task\n3. Update a task\n4. Delete a task");
        System.out.print("Enter your choice (1-4): ");
        int choice = scn.nextInt();

        switch (choice) {

            case 1:
                System.out.println("\n\nReading all tasks....\n");
                readTasks(tasks);
                break;

            case 2:
                System.out.println("\n\nCreating a new task....\n");
                tasks = createTask(tasks);
                saveTasksToFile(tasks);
                break;

            case 3:
                System.out.println("\n\nUpdating a task....\n");
                tasks = updateTask(tasks);
                saveTasksToFile(tasks);
                break;

            case 4:
                System.out.println("\n\nDeleting a task....\n");
                tasks = deleteTask(tasks);
                saveTasksToFile(tasks);
                break;

            default:
                System.out.println("\n\nInvalid choice!\nPlease enter a valid choice (1-4).");
                menu(tasks);
        }
        loopMenu(tasks);
    }

    public static String[] loadTasksFromFile() {
        String[] tasks = new String[20];
        try {
            File file = new File(filename);
            if (!file.exists()) {
                return tasks;
            }
            Scanner reader = new Scanner(file);
            int i = 0;
            while (reader.hasNextLine() && i < tasks.length) {
                String task = reader.nextLine();
                if (!task.trim().isEmpty()) {
                    tasks[i++] = task;
                }
            }
            reader.close();
            System.out.println("Tasks loaded from the file successfully!");
        } catch (Exception error) {
            System.out.println("An error occured while creating the file. ");
            System.out.println(error.getMessage());
        }
        return tasks;
    }

    public static void saveTasksToFile(String[] tasks) {
        try {
            FileWriter writer = new FileWriter(filename);
            for (String task : tasks) {
                if (task != null && !task.trim().isEmpty()) {
                    writer.write(task + "\n");
                }
            }
            writer.close();
            System.out.println("Tasks saved to the file successfully");
        } catch (Exception error) {

            System.out.println("An error occured while saving tasks to file.");
            System.out.println(error.getMessage());
        }
    }

    public static String getTask() {
        Scanner scn = new Scanner(System.in);
        String str = scn.nextLine();
        return str;
    }

    public static String[] createTask(String[] tasks) {
        System.out.print("Enter a task: ");
        String task = getTask();
        if (task != null && !task.isEmpty()) {
            for (int i = 0; i < tasks.length; i++) {
                if (tasks[i] == null) {
                    tasks[i] = task;
                    System.out.println("Task added at index " + (i + 1));
                    break;
                }
            }
        } else {
            System.out.println("Invalid task!. Task not added.");
        }
        return tasks;
    }

    public static void readTasks(String[] tasks) {
        if (tasks[0] != null && !tasks[0].isEmpty()) {
            for (int i = 0; i < tasks.length; i++) {
                if (tasks[i] != null) {
                    System.out.println(i + 1 + ": " + tasks[i]);
                }
            }
        } else {
            System.out.println("No tasks found!");
        }
    }

    public static String[] updateTask(String[] tasks) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Tasks:");
        readTasks(tasks);

        System.out.print("\nEnter the index of task to update: ");
        int index = scn.nextInt() - 1;
        if (index >= 0 && index < tasks.length && tasks[index] != null) {

            System.out.println("Current task: " + tasks[index]);

            System.out.print("Enter the new task: ");
            String newTask = getTask();

            if (newTask != null && !newTask.isEmpty()) {
                tasks[index] = newTask;
                System.out.println("Task updated at index " + (index + 1));
            } else {
                System.out.println("Invalid task!. Update cancelled.");
            }
        } else {
            System.out.println("Invalid index!");
        }
        return tasks;
    }

    public static String[] deleteTask(String[] tasks) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Tasks:");
        readTasks(tasks);
        System.out.print("\nEnter the inxed of task to delete: ");
        int index = scn.nextInt() - 1;
        String[] tasks2 = new String[20];

        if (index >= 0 && index < tasks.length && tasks[index] != null) {

            System.out.println("Selected task: " + tasks[index]);

            int j = 0;
            for (int i = 0; i < tasks.length; i++) {
                if (index != i) {
                    tasks2[j++] = tasks[i];
                }
                if (index == i) {
                    System.out.println("Task deleted at index " + (index + 1));
                }
            }
        } else {
            System.out.println("Invalid index!");
        }
        return tasks2;
    }
}