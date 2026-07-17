import java.util.Scanner;
 public class A5{
 	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
		String s1=sc.nextLine();
		for(int i=0;i<s1.length();i++){
			for(int j=0;j<=i;j++){
				char c=s1.charAt(j);
				System.out.print(c);
			}
			System.out.print("\n");
		}
       }
 }