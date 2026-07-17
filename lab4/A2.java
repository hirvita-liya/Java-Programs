import java.util.Scanner;
public class A2{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size n:");
       int n=sc.nextInt();
              int []arr=new int[n];
        for(int i=0;i<arr.n;i++){
            System.out.println("Enter element  = ");
            arr[i]=sc.nextInt();
        } int sum=0;
        for(int i=0;i<arr.n;i++){
             sum=sum+arr[i];
        }
       
       double avg=(double)sum/arr.n;
        System.out.println("average of all element is = "+avg);


       }} 