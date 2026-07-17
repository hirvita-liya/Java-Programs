import java.util.Scanner;
public class C8{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number 1:");
        int a=sc.nextInt();
        System.out.println("Enter number 2:");
        int b=sc.nextInt();
        int temp=0;
        for(int i=a;i<=b;i++){
            for(int j=2;j<=i;j++){
                if(i%j==0){
                    temp++;
                }
            }
            if(temp==1){
                System.out.println("its a prime number are ="+i);
            }
            temp=0;

            }
        }
    }

    