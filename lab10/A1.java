import java.util.Scanner;
public class A1{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of students:");
       int n=sc.nextInt();
       int total=0;
       try{
              int []marks =new int[5];
        for(int i=0;i<n;i++){
            System.out.print("Enter marks of student = ");
            marks [i]=sc.nextInt();
            total+=marks[i];}
int avg =total/n;

        } catch(ArithmeticException ae){
            System.out.println("ArithmeticException  occured please enter students ");
        } catch(ArrayIndexOutOfBoundsException aiobe){
          System.out.println(" ArrayIndexOutOfBoundsException occured Please enter max "+n+ "number of students ");   
        } System.out.println("bye...");
        }}