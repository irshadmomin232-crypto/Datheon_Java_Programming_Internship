import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        
        
        CSVLoader.loadStudentsFromFile("sample_student_grades.csv", manager);

        boolean running = true;

        while (running) {
            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Register Student");
            System.out.println("2. Assign/Update Grade");
            System.out.println("3. View All Academic Grade Sheets");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    
                    Student newStudent = new Student(id, name);
                    manager.addStudent(newStudent);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    String searchId = scanner.nextLine();
                    Student student = manager.findStudentById(searchId);

                    if (student != null) {
                        System.out.print("Enter Course Name (e.g., Math, Science, English, Computer): ");
                        String course = scanner.nextLine();
                        System.out.print("Enter Score (0-100): ");
                        double score = scanner.nextDouble();

                        student.addGrade(course, score);
                    } else {
                        System.out.println("Student not found with ID: " + searchId);
                    }
                    break;

                case 3:
                    manager.printAllReports();
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting application");
                    break;

                default:
                    System.out.println("Invalid option! Please choose between 1 and 4.");
            }
        }
        scanner.close();
    }
}