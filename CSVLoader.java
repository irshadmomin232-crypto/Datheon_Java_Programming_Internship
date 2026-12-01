import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVLoader {
    public static void loadStudentsFromFile(String filePath, GradeManager manager) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true; 

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] data = line.split(",");
                if (data.length >= 6) {
                    String id = data[0].trim();
                    String name = data[1].trim();
                    
                    double math = Double.parseDouble(data[2].trim());
                    double science = Double.parseDouble(data[3].trim());
                    double english = Double.parseDouble(data[4].trim());
                    double computer = Double.parseDouble(data[5].trim());

                   
                    Student student = new Student(id, name);
                    student.addGrade("Math", math);
                    student.addGrade("Science", science);
                    student.addGrade("English", english);
                    student.addGrade("Computer", computer);

                
                    manager.addStudentWithoutMessage(student);
                }
            }
            System.out.println("Dataset successfully loaded from " + filePath);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}