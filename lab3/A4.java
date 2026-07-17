import java.util.Scanner;
public class A4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number1:");
        float a=sc.nextFloat();
        System.out.println("Enter number2:");
        float b=sc.nextFloat();
        System.out.println("Enter number3:");
        float c=sc.nextFloat();
        float max = Math.max(a, Math.max(b,c));
        System.out.println("The maximum number is: " + max);

     
     }   

}