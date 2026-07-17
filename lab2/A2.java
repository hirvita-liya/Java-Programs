import java.util.Scanner;
public class A2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number 1");
		float a=sc.nextFloat();
		System.out.println("Enter number2:");
		float b=sc.nextFloat();
		System.out.println("Enter operation :");
		String s1=sc.next();
		if(s1.equals("+")){
			System.out.println("sum of two numbers = "+(a+b));
		}
		else if(s1.equals("-")){
		System.out.println("Difference of two numbers = "+(a-b));}
	    else if(s1.equals("*")){
			System.out.println("product of two numbers = "+(a*b));
		}
		else if(s1.equals("/")){
		System.out.println("division of two numbers = "+(a/b));}
		else{
			System.out.println("Invalid ");
		}
		
	}
}