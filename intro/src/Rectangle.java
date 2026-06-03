public class Rectangle extends Shape{

    int length, width;
    Rectangle(int length,int width)
    {
        this.length= length;
        this.width = width;
    }

    @Override
    double area() {
        return length*width;
    }

}
