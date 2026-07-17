class MyClass {
    // Instance variable
    int instanceVar = 10;
    // Static variable
    static int staticVar = 20;
        // Constructor
    public MyClass() {
        System.out.println("Instance Variable accessed using this: " + this.instanceVar);
        System.out.println("Static Variable accessed using this: " + this.staticVar);
    }
        // Static method
    public static void staticMethod() {
       // System.out.println("Static Variable accessed in static method: " + staticVar);
        // System.out.println("Instance Variable accessed using this in static method: " + this.instanceVar);
    }
}
public class C7 {
    public static void main(String[] args) {
       //object
        MyClass obj = new MyClass();
        // Call static method
        MyClass.staticMethod();
    }
}
