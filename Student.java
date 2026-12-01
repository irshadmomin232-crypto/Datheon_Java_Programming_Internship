import java.util.HashMap;
import java.util.Map;

public class Student {
    private String id;
    private String name;
    private Map<String, Double> grades; 

    
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Double> getGrades() {
        return grades;
    }

  
    public void addGrade(String course, double score) {
        if (score >= 0 && score <= 100) {
            grades.put(course, score);
        } else {
            System.out.println("Invalid score! Score must be between 0 and 100.");
        }
    }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double score : grades.values()) {
            sum += score;
        }
        return sum / grades.size();
    }
}