import java.util.Scanner;
public class A2{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
		float a=sc.nextFloat();
        if(a%2==0){
            System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
       }}