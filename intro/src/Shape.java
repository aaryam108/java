public abstract class Shape {

    int radius = 5;
    abstract double area(); // ABSTRACT, must be implemented

    void display(){
        System.out.println("This is a shape"); //must me inherited (concrete method) and need no override
    }


}


// 1. no object can be made or instantiated
// 2. abstract methods -> must be implemented
// 3. concrete methods -> are inherited