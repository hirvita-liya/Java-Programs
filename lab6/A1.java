import java.util.Scanner;
class circle{
	float radius;
public circle(float radius){
	this.radius=radius;
}
public double area(){
	double area=Math.PI*radius*radius;
	return area;
}}
public class A1{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
System.out.print("enter radius of circle=");
float radius=sc.nextFloat();

circle c1 = new circle(radius);
double area =c1.area();
System.out.println("Area of circle="+area);

}}