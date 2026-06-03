import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    //private static String system;

    public static void main(String[] args) {


//    System.out.println("hello world");
//
//    System.out.println(2+2);
//
//
//
//
//    int age = 24;
//    double price = 12.4;
//    char grade = 'A';
//    boolean agree = true;
//
//    System.out.println("age is: " +age);
//    System.out.println("price is: "+price);
//    System.out.println("grade is: "+grade);
//    System.out.println("Agree?: "+agree);
//
//    if (agree!=true)
//    {
//        System.out.println("you are a student");
//    }
//    else {
//        System.out.println("you are not a student");
//    }
//
//
//    String name = "aaryam";
//    System.out.println(name);
//
//
//
//    Scanner scanner = new Scanner(System.in);
//
//    System.out.println("enter your name:");
//    String fname = scanner.nextLine();
//
//    int year;
//    year = scanner.nextInt();
//    // next() doest read spaces
//    System.out.println("your name is: "+ fname);
//    System.out.println("year is: "+year);
//    scanner.close();
//
//    System.out.println(Math.abs(-4));
//    System.out.println(Math.pow(4,2));


//    String name = "aaryam";
//
//    String username = name.substring(0,4);
//
//    System.out.println(username);
//    System.out.println(username.indexOf('r'));
//

        // && -> and
        // ||-> or
        // ! -> not
//
//        System.out.println(addition(2,2));


        // array
//        int[] years  = {12,3,42,5,26,7};
//
//        for(int x: years)
//        {
//            System.out.println(x);
//        }
//        System.out.println(years[0]); //2
//        System.out.println(years.length); //6
//

        //sorting arrays

//        Arrays.sort(years); //sort array
//        for(int x: years)
//        {
//            System.out.println(x);
//        }

//        Scanner sc = new Scanner(System.in);
//
//        int[] marks = new int[5];
//
//        for(int i=0;i<5;i++)
//        {
//            marks[i] = sc.nextInt();
//        }
//        for(int i=0;i<5;i++)
//        {
//            System.out.println(marks[i]);
//        }
//
//        sc.close();
//
//
//        Car car = new Car();
//        System.out.println(car.make);
//        System.out.println(car.model);
//        System.out.println(car.price);
//        System.out.println(car.works);
//
//        car.Start();
//
//        Car car2 =new Car("bmw", "300", 2000, false);
//
//        System.out.println(car2.make);
//        System.out.println(car2.model);
//        System.out.println(car2.price);
//        System.out.println(car2.works);
//
//
//        System.out.println(Car.objs); //car and car2


        // INHERITANCE

//        Dog dog = new Dog();
//        Cat cat = new Cat();
//
//        dog.eat();
//        cat.eat();
//
//        dog.speaks();
//        cat.speaks();

//        Person person = new Person("aaryam","dev");
//        person.showName();
//
//        Student student = new Student("vishu", "dev",5.5);
//        student.showName(); //using parent method
//        student.showgpa(); // own method
//
// METHOD OVERRIDING
//            Dog dog = new Dog();
//            Cat cat = new Cat();
//            Fish fish = new Fish();
//
//            dog.move();
//            cat.move();
//            fish.move();


        // toString() method
//
//        Car car = new Car();
//
//        //System.out.println(car);// returns a hash code
//
//        //System.out.println(car.make+" "+car.model+" "+car.price+" "+car.works); //trying to print car object details
//
//        System.out.println(car); //prints the object details using toString() method


//    public static int addition(int x, int y)
//    {
//        return  x+y;
//    }


        // ABSTRACTION ~ classes and methods


        //Shape shape = new Shape();//abstract->>>cant create an object

//        Circle circle = new Circle(5);
//        Triangle triangle = new Triangle(5,4);
//        Rectangle rectangle = new Rectangle(5,5);
//
//        circle.display();
//        triangle.display();
//        rectangle.display();


        // POLYMORPHISM
//        Carx carx= new Carx();
//        Bike bike  = new Bike();
//        Boat boat = new Boat();
//
//        carx.go();
//        bike.go();
//        boat.go();
//
//
//        Vehicle[] vechicles = {carx, bike, boat}; //this is what they have in common
//
//
//        for(Vehicle vehicle: vechicles)
//        {
//            vehicle.go();
//        }
//    }
// RUNTIME POLYMORPHISM

//        Animal animal;
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("DOG 1 or CAT 2?: ");
//        int choice = sc.nextInt();
//
//
//        if(choice==1)
//        {
//            animal= new Dog();
//            animal.speaks();
//        }
//        else if(choice ==2) {
//            animal = new Cat();
//            animal.speaks();
//        }




//        BMW bmw = new BMW();
//
//        bmw.setter("hi", "dev",1);
//
//        System.out.println(bmw.getColor());
//        System.out.println(bmw.getModel());
//        System.out.println(bmw.getPrice());


            // ArrayList (dynamic)
//
//        ArrayList<Integer> list = new ArrayList<>();
//
//        list.add(3);
//        list.add(1);
//        list.add(2);
//        list.add(13);
//        list.add(4);
//
//
//        list.remove(3);
//        System.out.println(list);
//        System.out.println(list.get(1));
//        System.out.println(list.size());
//
//        Collections.sort(list); // sorting an array list
//
//        System.out.println(list);
//
//
//        for(int i: list){
//            System.out.println(i);
//        }
//
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("enter the elements");
//
//        ArrayList<Integer> grades = new ArrayList<>();
//        int totalnum = sc.nextInt();
//
//
//        for(int i=0;i<totalnum;i++)
//        {
//            grades.add(sc.nextInt());
//        }
//
//
//        for(int j :grades)
//        {
//            System.out.println(j);
//        }



        // WRAPPERCLASS


        // int a = 13;

        //Integer a = new Integer(13);

//        Integer a = 13;
//
//        int x = (int)13;
//
//        String thing = "123";
//
//        System.out.println(Integer.parseInt(thing));
//        System.out.println(thing.charAt(0));
//        System.out.println(x);

            // HASHMAPS
//        HashMap<Integer,Integer> hm = new HashMap<>();
//
//        hm.put(2, 4);
//        hm.put(3,6);
//        hm.put(24, 4);
//        hm.put(3,61);
//        hm.put(22, 4);
//        hm.put(3,16);
//
//
//
//
//        System.out.println(hm);
//
//
//        hm.remove(3);
//
//        System.out.println(hm);
//
//
//        System.out.println(hm.get(22));
//
//        System.out.println(hm.containsKey(22));
//        System.out.println(hm.containsValue(4));
//
//        System.out.println(hm.size());
//
//        for(Integer key: hm.keySet()){
//
//            System.out.println(key+" -> "+hm.get(key));
//
//        }



    }



}
// a comment

/* a multi line comment */