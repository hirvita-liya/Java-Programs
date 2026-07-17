class Complex{
	int real;
	int img;//constructor
	public Complex(int real,int img){
		this.real=real;
		this.img=img;
	}//method
	public void addition(Complex other){
		this.real= this.real+ other.real;
		this.img=this.img + other.img; 
System.out.println("Addition of complex number is : "+this.real+ "+" +this.img+"i");
	  	}
}
public class B5{
	public static void main(String[] args){
	    Complex c1=new Complex(3,8);
	    Complex c2=new Complex(15,6);
	    c1.addition(c2);
	}}