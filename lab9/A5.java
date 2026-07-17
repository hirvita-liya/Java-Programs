interface Shape{
    void getArea() ;
}
class Rectangle implements Shape{
public  void getArea() ;
{  System.out.println("Area of rectrangle");
}
}class Circle implements Shape{
  public  void getArea() ;
{  System.out.println("Area of Circle");
}  
}
class Triangle implements Shape{
    public  void getArea() ;
{  System.out.println("Area of Triangle");
}
}public class A5 {
    public static void main(String[] args){
        Rectangle r=new.Rectangle();
        Circle c=new.Circle();
        Triangle t= new.Triangle();
        r.Rectangle();
        c.Circle();
        t.Triangle();

    }
}
// get che so it should return something not void 
//class child class ane parent interface so use implents