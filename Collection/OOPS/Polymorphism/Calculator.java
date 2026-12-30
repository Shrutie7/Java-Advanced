package Collection.OOPS.Polymorphism;

public class Calculator {
    //same methods different params --> overloaded methods --> method overloading --> COMPILE TIME POLYMORPHISM
    public int add(int a, int b){return a+b;}
    public int add(int a,int b,int c){return a+b+c;}
    public double add(double a , double b){return a+b;}

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(1,2));
        System.out.println(calculator.add(1,2,3));
        System.out.println(calculator.add(1.5,2.4));
    }
}
