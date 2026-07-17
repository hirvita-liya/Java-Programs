import java.util.Scanner;
public class A5{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number :");
		int n=sc.nextInt();
        int a=0;
       for(int i=2;i<=n;i++){
        if(n%i==0){
              a++;
              }}
              if(a==1){
        System.out.println("its a prime number");}
        else{
         System.out.println("its a not prime number");
        }}}
       