import java.util.Scanner;
public class countdigit{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number1:");
        int number=sc.nextInt();
        int count=0;
         while (number != 0) {
            number /= 10; 
            count++;
           
        }System.out.println("digits="+count);
    }}