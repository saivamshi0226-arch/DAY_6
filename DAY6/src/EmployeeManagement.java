import java.util.ArrayList;
import java.util.Scanner;
class Employee {
    String name;
    int age;
    String designation;
    double salary;
    Employee(String name, int age, String designation, double salary) {
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }
}
public class EmployeeManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();
    static void create() {
        while (true) {
            String name;
            while (true) {
                System.out.print("Enter employee name: ");
                name = sc.nextLine().trim();
                int spaces = 0;
                for (int i = 0; i < name.length(); i++) {
                    if (name.charAt(i) == ' ') {
                        spaces++;
                    }
                }
                boolean validName = true;
                if (name.isEmpty()) {
                    System.out.println("Wrong input! Name cannot be empty.");
                    validName = false;
                } else if (spaces > 2) {
                    System.out.println("Wrong input! Maximum 2 spaces allowed.");
                    validName = false;
                } else {
                    for (int i = 0; i < name.length(); i++) {
                        char ch = name.charAt(i);
                        if (!Character.isLetter(ch) && ch != ' ') {
                            validName = false;
                            break;
                        }
                    }
                    if (!validName) {
                        System.out.println(
                            "Wrong input! Name should contain only letters."
                        );
                    }
                }
                if (validName) {
                    break;
                }
            }
            int age;
            while (true) {
                System.out.print("Enter employee age: ");
                try {
                    age = Integer.parseInt(sc.nextLine());
                    if (age >= 16 && age <= 66) {
                        break;
                    } else {
                        System.out.println(
                            "Wrong input! Age must be between 16 and 66."
                        );
                    }
                } catch (Exception e) {
                    System.out.println(
                        "Wrong input! Enter a valid age."
                    );
                }
            }
            String designation;
            double salary;
            while (true) {
                System.out.print(
                    "Enter designation (Manager/Tester/Programmer): "
                );
                designation = sc.nextLine().trim();
                if (designation.equalsIgnoreCase("Manager")) {
                    designation = "Manager";
                    salary = 25000;
                    break;
                } else if (designation.equalsIgnoreCase("Tester")) {
                    designation = "Tester";
                    salary = 20000;
                    break;
                } else if (designation.equalsIgnoreCase("Programmer")) {
                    designation = "Programmer";
                    salary = 15000;
                    break;
                } else {
                    System.out.println(
                        "Wrong input! Enter Manager, Tester or Programmer."
                    );
                }
            }
            Employee e = new Employee(
                name,
                age,
                designation,
                salary
            );
            employees.add(e);
            System.out.println("\nEmployee added successfully!");
            System.out.println("\n--- Employee Details ---");
            System.out.println("Name: " + e.name);
            System.out.println("Age: " + e.age);
            System.out.println("Designation: " + e.designation);
            System.out.println("Salary: ₹" + e.salary);
            System.out.print(
                "\nDo you want to add another employee? (yes/no): "
            );
            String answer = sc.nextLine();
            if (answer.equalsIgnoreCase("no")) {
                break;
            }
            if (!answer.equalsIgnoreCase("yes")) {
                System.out.println(
                    "Wrong input! Returning to main menu."
                );
                break;
            }
        }
    }
    static void display() {
        if (employees.isEmpty()) {
            System.out.println(
                "No employee records available."
            );
            return;
        }
        System.out.println(
            "\n========== ALL EMPLOYEES =========="
        );
        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("-------------------------");
            System.out.println("Name: " + e.name);
            System.out.println("Age: " + e.age);
            System.out.println("Designation: " + e.designation);
            System.out.println("Salary: ₹" + e.salary);
        }
    }
    static void raiseSalary() {
        if (employees.isEmpty()) {
            System.out.println(
                "No employee records available."
            );

            return;
        }

        System.out.println(
            "\n===== WHOSE SALARY DO YOU WANT TO RAISE? ====="
        );

        for (int i = 0; i < employees.size(); i++) {

            Employee e = employees.get(i);

            System.out.println(
                (i + 1) + ". " +
                e.name + " - " +
                e.designation + " - ₹" +
                e.salary
            );
        }

        // EMPLOYEE NUMBER
        int employeeNumber;

        while (true) {

            System.out.print("\nEnter employee number: ");

            try {

                employeeNumber = Integer.parseInt(sc.nextLine());

                if (employeeNumber >= 1 &&
                    employeeNumber <= employees.size()) {

                    break;

                } else {

                    System.out.println(
                        "Wrong input! Enter a correct employee number."
                    );
                }

            } catch (Exception e) {

                System.out.println(
                    "Wrong input! Enter a number."
                );
            }
        }

        Employee e = employees.get(employeeNumber - 1);

        System.out.println(
            "\n===== SELECTED EMPLOYEE ====="
        );

        System.out.println("Name: " + e.name);
        System.out.println("Designation: " + e.designation);
        System.out.println("Current Salary: ₹" + e.salary);
        double percent;
        while (true) {
            System.out.print(
                "\nEnter salary raise percentage (1-10%): "
            );
            try {
                percent = Double.parseDouble(sc.nextLine());
                if (percent >= 1 && percent <= 10) {
                    break;
                } else {
                    System.out.println(
                        "Wrong input! Raise must be between 1% and 10%."
                    );
                }
            } catch (Exception ex) {
                System.out.println(
                    "Wrong input! Enter a valid percentage."
                );
            }
        }
        double oldSalary = e.salary;
        double raiseAmount =
            oldSalary * percent / 100;
        e.salary =
            oldSalary + raiseAmount;
        System.out.println(
            "\n========== SALARY UPDATED =========="
        );
        System.out.println("Employee: " + e.name);
        System.out.println("Designation: " + e.designation);
        System.out.println("Old Salary: ₹" + oldSalary);
        System.out.println(
            "Raise Percentage: " + percent + "%"
        );
        System.out.println(
            "Raise Amount: ₹" + raiseAmount
        );
        System.out.println(
            "New Salary: ₹" + e.salary
        );
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println(
                "\n===== EMPLOYEE MANAGEMENT ====="
            );
            System.out.println("1. Create Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Raise Salary");
            System.out.println("4. Exit");
            while (true) {
                System.out.print("Enter choice: ");
                try {
                    choice = Integer.parseInt(sc.nextLine());
                    if (choice >= 1 && choice <= 4) {
                        break;
                    } else {
                        System.out.println(
                            "Wrong input! Enter 1, 2, 3 or 4."
                        );
                    }
                } catch (Exception e) {
                    System.out.println(
                        "Wrong input! Enter a number."
                    );
                }
            }
            if (choice == 1) {
                create();
            } else if (choice == 2) {
                display();
            } else if (choice == 3) {
                raiseSalary();
            } else if (choice == 4) {
                System.out.println(
                    "\nThank you for using Employee Management System!"
                );
            }
        } while (choice != 4);
        sc.close();
    }
}