import java.util.Scanner;
class count {
    private static int count = 0;
    //constructor
    public count() {
            count++;
    }
    // Static method 
    public static int getcount() {
        return count;
    }
}
public class B6 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter number of object=");
        int n=sc.nextInt();
        count c;
      for(int i=0;i<n;i++){
        c=new count();
      }
        System.out.println("Number of objects created: " +count.getcount());
    }
}
