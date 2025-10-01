package compositeapp.app;
import compositeapp.model.Employee;
import compositeapp.model.Manager;
import java.util.Scanner;

public class CompositePatternDemo {
    public static void main(String[] args) {
        // Build a company hierarchy
        Employee CEO = new Manager("John", "CEO", 30000);

        Employee headSales = new Manager("Robert", "Head Sales", 20000);
        Employee headMarketing = new Manager("Michel", "Head Marketing", 20000);

        Employee clerk1 = new Employee("Laura", "Marketing", 10000);
        Employee clerk2 = new Employee("Bob", "Marketing", 10000);

        Employee salesExecutive1 = new Employee("Richard", "Sales", 10000);
        Employee salesExecutive2 = new Employee("Rob", "Sales", 10000);

        // Setting hierarchy
        CEO.add(headSales);
        CEO.add(headMarketing);

        headSales.add(salesExecutive1);
        headSales.add(salesExecutive2);

        headMarketing.add(clerk1);
        headMarketing.add(clerk2);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Company Hierarchy ---");
            System.out.println("1. Show CEO");
            System.out.println("2. Show Department Heads");
            System.out.println("3. Show All Employees");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(CEO);
                    break;

                case 2:
                    for (Employee head : CEO.getSubordinates()) {
                        System.out.println(head);
                    }
                    break;

                case 3:
                    System.out.println(CEO);
                    for (Employee head : CEO.getSubordinates()) {
                        System.out.println("  " + head);
                        for (Employee emp : head.getSubordinates()) {
                            System.out.println("    " + emp);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Company Hierarchy Viewer. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}
