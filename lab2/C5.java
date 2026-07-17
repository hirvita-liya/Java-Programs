import java.util.Scanner;
public class C5{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
     	System.out.println("Enter number1:");
		float a=sc.nextFloat();
        System.out.println("Enter number2:");
        float b=sc.nextFloat();
        System.out.println("Enter number3:");
        float c=sc.nextFloat();
        if(a>b){
            if(a>c){
                System.out.println("Largest number ="+a);
            }
            if(b>c){
                System.out.println("Largest number ="+b);
            }else{
                System.out.println("Largest number ="+c);
            }

        }
     }   

}