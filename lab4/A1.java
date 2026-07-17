import java.util.Scanner;
public class A1{
	public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string:");
	    String s1=sc.nextLine();
        int vowel=0,consonant=0;
        char ch;
        for(int i=0;i<s1.length();i++){
         ch=s1.charAt(i);
            if(ch==' '){
                continue;}
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            vowel++;}
            else{consonant++;}
             
           }
        System.out.println("count of vowel = "+vowel);
         System.out.println("count of consonant = "+consonant);}
       }