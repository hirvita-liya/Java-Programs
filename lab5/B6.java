import java.util.Scanner;
 public class B6{
 	public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter n:");
	int n=sc.nextInt();
	for(int i=0;i<n;i++){
		for(int j=0;j<=i;j++){
			if(i%n!=0 && j==3){
				System.out.print("*");}
			if(i%n==0){
				System.out.print("*");}			}
                   
		}System.out.print("/n");
		for(int k=n;k>=0;k--){
			for(int j=0;j<=i;j++){
				System.out.print(" ");
			}
			System.out.print("/n");
		}
	}

}
	