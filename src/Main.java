import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, String> employees = new HashMap<>();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Employee Record Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1: {

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID already exists!");
                        break;
                    }

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    employees.put(id, name);

                    System.out.println("Employee added successfully!");
                    break;
                }

                case 2: {

                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {

                        System.out.println("\n===== Employee Records =====");

                        for (Map.Entry<Integer, String> entry : employees.entrySet()) {

                            System.out.println(
                                    "ID: " + entry.getKey() +
                                            " | Name: " + entry.getValue()
                            );
                        }
                    }

                    break;
                }

                case 3: {

                    System.out.print("Enter Employee ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (employees.containsKey(id)) {

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        employees.put(id, newName);

                        System.out.println("Employee updated successfully!");

                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;
                }

                case 4: {

                    System.out.print("Enter Employee ID to delete: ");
                    int id = sc.nextInt();

                    if (employees.containsKey(id)) {

                        employees.remove(id);

                        System.out.println("Employee deleted successfully!");

                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;
                }

                case 5: {

                    System.out.print("Enter Employee ID to search: ");
                    int id = sc.nextInt();

                    if (employees.containsKey(id)) {

                        System.out.println(
                                "Employee Found -> ID: " + id +
                                        " | Name: " + employees.get(id)
                        );

                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;
                }

                case 6: {

                    System.out.println("Exiting...");
                    running = false;
                    break;
                }

                default: {
                    System.out.println("Invalid choice!");
                }
            }
        }

        sc.close();
    }
}