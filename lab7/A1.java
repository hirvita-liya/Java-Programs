import java.util.Scanner;

class Student {
    // Data members
    private String id_no;
    private int no_of_subjects_registered;
    private String[] subject_codes;
    private int[] subject_credits;
    private String[] grade_obtained;
    private double spi;

    // Constructor to initialize data members
    public Student(String id_no, int no_of_subjects_registered, String[] subject_codes, 
                   int[] subject_credits, String[] grade_obtained) {
        this.id_no = id_no;
        this.no_of_subjects_registered = no_of_subjects_registered;
        this.subject_codes = subject_codes;
        this.subject_credits = subject_credits;
        this.grade_obtained = grade_obtained;
    }

    // Method to calculate SPI
    public void calculate_spi() {
        double total_credits = 0;
        double total_points = 0;
        
        // Grade to points mapping
        Map<String, Integer> gradePoints = new HashMap<>();
        gradePoints.put("A+", 10);
        gradePoints.put("A", 9);
        gradePoints.put("B+", 8);
        gradePoints.put("B", 7);
        gradePoints.put("C+", 6);
        gradePoints.put("C", 5);
        gradePoints.put("D+", 4);
        gradePoints.put("D", 3);
        gradePoints.put("F", 0);

        // Calculate total credits and total points
        for (int i = 0; i < no_of_subjects_registered; i++) {
            int credit = subject_credits[i];
            String grade = grade_obtained[i];
            total_credits += credit;
            total_points += gradePoints.getOrDefault(grade, 0) * credit;
        }
        
        // Calculate SPI
        if (total_credits > 0) {
            spi = total_points / total_credits;
        } else {
            spi = 0;
        }
    }

    // Method to get SPI value
    public double getSpi() {
        return spi;
    }

    // Method to print Student details along with SPI
    public void printStudentDetails() {
        System.out.println("Student ID: " + id_no);
        System.out.printf("SPI: %.2f\n", spi);
    }
}

public class A1{
    public static void main(String[] args) {
        // Get the number of students from the command line arguments
        int n = Integer.parseInt(args[0]);

        // Instantiate the array to store student objects
        Student[] students = new Student[n];
        int index = 1;

        // Process data for each student
        for (int i = 0; i < n; i++) {
            String id_no = args[index++];
            int no_of_subjects_registered = Integer.parseInt(args[index++]);
            String[] subject_codes = args[index++].split(",");
            int[] subject_credits = Arrays.stream(args[index++].split(","))
                                          .mapToInt(Integer::parseInt)
                                          .toArray();
            String[] grade_obtained = args[index++].split(",");
            
            // Create a new student object and calculate SPI
            students[i] = new Student(id_no, no_of_subjects_registered, subject_codes, subject_credits, grade_obtained);
            students[i].calculate_spi();
        }

        // Print the details of each student including their SPI
        for (Student student : students) {
            student.printStudentDetails();
        }
    }
}
