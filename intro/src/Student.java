public class Student extends Person{

    double gpa;

    Student(String first, String last, double gpa){
//
//        this.first = first;
//        this.last = last;
        super(first,last);// calls constructor of the parent class
        this.gpa = gpa;

    }
    void showgpa(){

        System.out.println(this.gpa);
    }
}
