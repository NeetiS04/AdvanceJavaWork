package all;

sealed class Shape permits Circle, Rectangle{

}
non-sealed class Circle extends Shape{

}
final class Rectangle extends Shape{

}

public class MainSealed {
    
}
