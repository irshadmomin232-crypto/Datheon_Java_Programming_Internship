import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class GradeManager {
    private List<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student registered successfully!");
    }

    public void addStudentWithoutMessage(Student student) {
        students.add(student);
    }

    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public void printAllReports() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\n==================================================================");
        System.out.printf("%-8s | %-18s | %-25s | %-6s\n", "ID", "Name", "Courses & Scores", "GPA");
        System.out.println("------------------------------------------------------------------");

        for (Student s : students) {
            StringBuilder gradeStr = new StringBuilder();
            for (Map.Entry<String, Double> entry : s.getGrades().entrySet()) {
                gradeStr.append(entry.getKey()).append(":").append(entry.getValue()).append(" ");
            }
            System.out.printf("%-8s | %-18s | %-25s | %-6.2f\n", 
                s.getId(), 
                s.getName(), 
                gradeStr.toString(), 
                s.calculateGPA());
        }
        System.out.println("==================================================================");
        
        computeClassMetrics();
    }

    public void computeClassMetrics() {
        if (students.isEmpty()) return;

        List<Double> allGPAs = new ArrayList<>();
        for (Student s : students) {
            allGPAs.add(s.calculateGPA());
        }

        double sum = 0;
        double classAverage = 0;
        if (!allGPAs.isEmpty()) {
            for (double gpa : allGPAs) {
                sum += gpa;
            }
            classAverage = sum / allGPAs.size();
        }

        Collections.sort(allGPAs);
        double median = 0;
        int size = allGPAs.size();
        if (size > 0) {
            if (size % 2 == 0) {
                median = (allGPAs.get(size / 2 - 1) + allGPAs.get(size / 2)) / 2.0;
            } else {
                median = allGPAs.get(size / 2);
            }
        }

        System.out.printf("Class Overall Average GPA: %.2f\n", classAverage);
        System.out.printf("Class Overall Median GPA : %.2f\n", median);
        System.out.println("==================================================================");
    }
}