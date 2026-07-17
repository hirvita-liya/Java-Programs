import java.util.Scanner;

class Student{
  int id_no;
  int no_of_subjects_registered; 
  String[] subject_code;
  int[] credit;
  String[] grade;
  double spi;

  public Student(int id_no,int no_of_subjects_registered, String[] subject_code,int[] credit,String[] grade){
    this.id_no=id_no;
    this.no_of_subjects_registered=no_of_subjects_registered;
    this.subject_code=subject_code;
    this.credit=credit;
    this.grade=grade;
    
  }

  public double calculate_spi(){
    int sum=0;
    int gradepoint=0;
    int totalcredit=0;
    for(int i=0;i<no_of_subjects_registered;i++){

    switch(grade[i]){
      case "A":
         gradepoint=10;
        break;
      case "B":
         gradepoint=9;
        break;
      case "C":
         gradepoint=8;
        break;
      case "D":
         gradepoint=7;
        break;
      default:
         System.out.println("no gradepoint find");
        }
    sum+=gradepoint*credit[i];
    totalcredit+=credit[i];
    }
     // double spi=(((no_of_subjects_registered* credit)+ grade)/no_of_subjects_registered);
     //  System.out.println(spi);
    
    spi=(sum)/totalcredit;
    return spi; 
  }
}

public class a1{
  public static void main(String[] args){
    Scanner sc=new Scanner (System.in);
    System.out.println("Enter the id no.");
    int id_no=sc.nextInt();

    System.out.println("Enter the number of subjects :");
    int no_of_subjects_registered=sc.nextInt();
    
    System.out.println("Enter the subject code");
    String[] subject_code=new String[no_of_subjects_registered];
    for(int i=0;i<no_of_subjects_registered;i++){
      subject_code[i]=sc.next();
    }
    
    System.out.println("Enter the credit");
    int[] credit=new int[no_of_subjects_registered];
    for(int i=0;i<no_of_subjects_registered;i++){
      credit[i]=sc.nextInt();
    }
    
    System.out.println("Enter the grade");
    String[] grade=new String[no_of_subjects_registered];
    for(int i=0;i<no_of_subjects_registered;i++){
      grade[i]=sc.next(); 
    }

    Student s1= new Student( id_no,no_of_subjects_registered,subject_code,credit,grade);
    double spii=s1.calculate_spi();
    System.out.println(spii);
  }
}