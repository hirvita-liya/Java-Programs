import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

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
        HashMap<String, Integer> gradePoints = new HashMap<>();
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
public class A1final{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
          System.out.print("enter number of students=");
                int n=sc.nextInt();
         Student[] students = new Student[n];
               for (int i = 0; i <n; i++) {
               System.out.print("enter student id number =");
                int id=sc.nextInt();
                 System.out.print("enter number of subject registered =");
                int a=sc.nextInt();
                String[] code =new String[a];
           int[] credit =new int[a];
           String[] obtain=new String[a];
                for(int j=0;j<=i;j++){
                    System.out.print("enter subject credit =");
                credit[j]=sc.nextInt();
                sc.nextLine();
                     System.out.print("enter subject code=");
                code[j]=sc.nextLine();
                 
                 System.out.print("enter grade obtain =");
               obtain[j]=sc.nextLine();
                }
                 student.printStudentDetails(); }
           
           
    }
}
