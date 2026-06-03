public class Triangle extends Shape{

    int base, height;

    Triangle(int base, int height){

        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return (1/2 * base* height);
    }

}
