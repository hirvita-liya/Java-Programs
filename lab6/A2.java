import java.util.Scanner;
class Time{
	int hour;
	int minute;
	int second;
public Time(int hour,int minute,int second);
	this.hour=hour;
	this.minute=minute;
	this.second=second;
}
public void addtime (Time t){
	int m=this.hour+t.hour;
	int n=this.minute+t.minute;
	int o=this.second+t.second;
	if(o>=60){
		this.minute++;
		this.second=this.second-60;
	}
	if(n>=60){
		this.hour++;
		this.minute=this.minute-60;
	}
	}
public class A2{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("enter hour 1=");
int hour1=sc.nextInt();
System.out.print("enter minute 1=");
int minute1=sc.nextInt();
System.out.print("enter second 1=");
int second1=sc.nextInt();

System.out.print("enter hour 2=");
int hour2=sc.nextInt();
System.out.print("enter minute 2=");
int minute2=sc.nextInt();
System.out.print("enter second 2=");
int second2=sc.nextInt();


System.out.println("Addition of time="+m+":"+n+":o");

}}