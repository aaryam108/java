public class Car {

    String make = "Ford";
    String model = "Mustang";
    int price = 200;
    boolean works = true;
    static int objs = 0;

    void Start(){
        System.out.println("you started the engine");

    }

    Car(){
        System.out.println("an object created");
        objs++;
    }
    Car(String make, String model, int price, boolean works){

        this.make = make;
        this.model = model;
        this.price = price;
        this.works = works;
        objs++;

        System.out.println("object created and initialized");


    }
    @Override
    public String toString(){

        return(this.make+" "+this.model+" "+this.price+" "+this.works);
    }

}
