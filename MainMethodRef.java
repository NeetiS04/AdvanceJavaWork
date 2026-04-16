class Circle{
    Circle(){
        System.out.println("Constructor of circle");
    }
    static double area(int r){
        return Math.PI*r*r;
    }
}

@FunctionalInterface
interface Area{
    double getArea(int num);
}

public class MainMethodRef {
    public static void main(String[] args) {
        Circle c = new Circle();
        Area ca = Circle::area;
       System.out.println("Area = " +ca.getArea(34));
    }
}
