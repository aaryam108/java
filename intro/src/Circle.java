import java.util.*;
public class Circle extends Shape{

    int radius;

    Circle(int radius)
    {
        this.radius = radius;
    }


    @Override
    double area() {
        return Math.PI * radius * radius;
    }

}
