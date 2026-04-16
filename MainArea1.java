package Abstractraction;
abstract class Area {
    abstract void getArea();
}

interface Main {

    
}
class Rectangle extends Area{
    int l ,b;
    Rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }
    @Override
    void getArea(){
        int r = l*b;
        System.out.println("Area of Rectangle is "+r);
    }
    void displayResult(){
        System.out.println("Thsi is display function in rectangle");
    }

}
public class MainArea1{
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(2,5);
        r1.getArea();
        r1.displayResult();
        Area r2 = new Rectangle(8,9);
        r2.getArea();
        Area circle = new Area(){
            int r= 5;
            void getArea(){
                double result = 3.14*r*r;
                System.out.println("Area of circle = "+result);
            }
        };
        circle.getArea();
    }
}
