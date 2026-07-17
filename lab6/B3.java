import java.util.Scanner;
 class vowel{
 	int a,e,i,o,u;
 	String s1;
 
 public vowel(String s1){
      this.s1=s1;
 }
public void v1(){
	  char ch;
        for(int j=0;j<s1.length();j++){
         ch=s1.charAt(j);
            if(ch==' '){
                continue;}
            if(ch=='a'){
            	a++;
            }if(ch=='e'){
            	e++;
            }
             if(ch=='i'){
            	i++;
            }if(ch=='o'){
            	o++;
            }
            if(ch=='u'){
            	u++;
            }
           }
         System.out.println("vowel a:"+a);
         System.out.println("vowel e:"+e);
         System.out.println("vowel i:"+i);
         System.out.println("vowel o:"+o);
         System.out.println("vowel u:"+u);
   }
}
public class B3{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter string:");
	    String s1=sc.nextLine();
	    while(s1.equals("quit"))
	     {
           	break;
          }
        vowel v=new vowel(s1);
        v.v1();//object 
       
      
         }}  
          
	
