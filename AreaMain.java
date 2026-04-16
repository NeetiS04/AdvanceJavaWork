package Abstractraction;
abstract class Area{  // Abstract class is a incomplete class.
    int r,l,b;
    Area(String msg){
        System.out.println(msg);
    }
    void getArea(){
        System.out.println("This is area class");
    }
}
class Circle extends Area{
    double PI = 3.14;
    Circle(int r){
        super("This is area constructor");
        this.r =r;
    }
    void getCircleArea(){
        // super.r = r;
        double result = PI*super.r*super.r;
        System.out.println("Area of circle = "+result);
    }
}

public class AreaMain {
    public static void main(String[] args){
        
        Circle c = new Circle(3);
        c.getArea();
        c.getCircleArea();
        // Area a = new Circle(34);
        // a.getArea();
    }
}
