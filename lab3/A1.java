import java.util.Scanner;
public class A1{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks in maths:");
		float a=sc.nextFloat();
        System.out.println("Enter marks in english:");
        float b=sc.nextFloat();
        System.out.println("Enter marks in computer:");
        float c=sc.nextFloat();
        System.out.println("Enter marks in ss:");
		float d=sc.nextFloat();
        System.out.println("Enter marks in science:");
        float e=sc.nextFloat();
        float sum=(a+b+c+d+e)/5;
        System.out.println("total marks:"+(a+b+c+d+e));
        if(sum>=60){
           
                System.out.println("first division");
            }
         if(sum>50 && sum<=59){
           
                System.out.println("second division");
            }
         if(sum>40 && sum<=49){
           
                System.out.println("third division");
            }
         if(sum<40){
           
                System.out.println("fail");
            }   

        }
     }   


	
