import java.util.Scanner;
public class B2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
     	System.out.println("Enter temperature in fahrenheit:");
		float f=sc.nextFloat();
        System.out.println("temperature in celsius="+((f-32)*5/9));
   }
}