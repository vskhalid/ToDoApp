import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();
        ArrayList<Boolean> completed = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== TO DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            // ADD TASK
            if (choice == 1) {

                System.out.print("Enter Task: ");
                String task = sc.nextLine();

                tasks.add(task);
                completed.add(false);

                System.out.println("Task Added!");

            }

            // VIEW TASKS
            else if (choice == 2) {

                if (tasks.size() == 0) {

                    System.out.println("No Tasks Available!");

                } else {

                    System.out.println("\n----- TASKS -----");

                    for (int i = 0; i < tasks.size(); i++) {

                        if (completed.get(i)) {
                            System.out.println((i + 1) + ". [✓] " + tasks.get(i));
                        } else {
                            System.out.println((i + 1) + ". [ ] " + tasks.get(i));
                        }
                    }
                }
            }

            // MARK COMPLETED
            else if (choice == 3) {

                if (tasks.size() == 0) {

                    System.out.println("No Tasks Available!");

                } else {

                    System.out.println("\n----- TASKS -----");

                    for (int i = 0; i < tasks.size(); i++) {

                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }

                    System.out.print("Enter Task Number: ");
                    int num = sc.nextInt();

                    if (num > 0 && num <= tasks.size()) {

                        completed.set(num - 1, true);

                        System.out.println("Task Completed!");

                    } else {

                        System.out.println("Invalid Task Number!");
                    }
                }
            }

            // DELETE TASK
            else if (choice == 4) {

                if (tasks.size() == 0) {

                    System.out.println("No Tasks Available!");

                } else {

                    System.out.println("\n----- TASKS -----");

                    for (int i = 0; i < tasks.size(); i++) {

                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }

                    System.out.print("Enter Task Number: ");
                    int num = sc.nextInt();

                    if (num > 0 && num <= tasks.size()) {

                        tasks.remove(num - 1);
                        completed.remove(num - 1);

                        System.out.println("Task Deleted!");

                    } else {

                        System.out.println("Invalid Task Number!");
                    }
                }
            }

            // EXIT
            else if (choice == 5) {

                System.out.println("Exiting Application...");

            }

            // INVALID
            else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}