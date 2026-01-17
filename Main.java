import java.util.Scanner;
import java.util.*;

//main class to run the student management system
public class Main{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n----- Student Management System -----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
        

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id;
                    try {
                        id = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("ID must be a number.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();   

                    System.out.print("Enter Marks: ");
                    int marks;
                    try {
                        marks = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Marks must be a number.");
                        break;
                    }

                    service.addstudent(id, name, marks);
                    break;

                case 2:
                    service.viewstudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId;
                    try {
                        deleteId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("ID must be a number.");
                        break;
                    }

                    service.deletestudent(deleteId);
                    break;

                case 4:
                    System.out.println("Great Job!! Exiting program. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Opps!! Invalid choice.Please try again.");
            }
        }
    }
}