import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        try {
            manager.loadFromFile();
        } catch (IOException e) {
            System.out.println("Warning: Could not load existing records: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student   2. Edit Student   3. Delete Student");
            System.out.println("4. Search by ID  5. Search by Name 6. View All   7. Save & Exit");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Email: ");
                        String email = sc.nextLine().trim();
                        System.out.print("Course: ");
                        String course = sc.nextLine().trim();
                        System.out.print("GPA (0-10): ");
                        double gpa = Double.parseDouble(sc.nextLine().trim());
                        manager.addStudent(new Student(id, name, email, course, gpa));
                        System.out.println("Student added successfully.");
                        break;
                    case 2:
                        System.out.print("Enter ID to edit: ");
                        int editId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New Name: ");
                        String newName = sc.nextLine().trim();
                        System.out.print("New Course: ");
                        String newCourse = sc.nextLine().trim();
                        System.out.print("New GPA: ");
                        double newGpa = Double.parseDouble(sc.nextLine().trim());
                        manager.editStudent(editId, newName, newCourse, newGpa);
                        System.out.println("Student updated successfully.");
                        break;
                    case 3:
                        System.out.print("Enter ID to delete: ");
                        int delId = Integer.parseInt(sc.nextLine().trim());
                        System.out.println(manager.deleteStudent(delId) ? "Deleted." : "ID not found.");
                        break;
                    case 4:
                        System.out.print("Enter ID: ");
                        Student found = manager.searchStudent(Integer.parseInt(sc.nextLine().trim()));
                        System.out.println(found != null ? found : "No student found.");
                        break;
                    case 5:
                        System.out.print("Enter Name: ");
                        List<Student> results = manager.searchStudent(sc.nextLine().trim());
                        results.forEach(System.out::println);
                        break;
                    case 6:
                        manager.getAllStudentsSortedById().forEach(System.out::println);
                        break;
                    case 7:
                        manager.saveToFile();
                        System.out.println("Records saved to students.csv. Exiting.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Please enter a valid numeric value.");
            } catch (StudentValidationException | IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}
