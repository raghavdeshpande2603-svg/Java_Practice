
// A contructor in java is a special memeber that is called when an obkect is created.A constructor has the same name as the class.
// this is example of default constructors
import java.util.Scanner;
class student {
    Scanner sc = new Scanner(System.in);
    String name;

    student (String name){ //contructors syntax
        this.name = name;
    }
    void display() {
        System.err.println("Enter name here:" );
        String name = sc.next();
        System.out.println("Name: " + name);
    }

}
public class constructors {
    public static void main(String[] args) {
        student s1 = new student("");
        s1.display();
    }
}
//lets try out an example of an copy contructor
class Student {
    int id;
    String name;
    long prn;

    //parametrized contructors syntax
    Student (int id, String name, long prn){
        this.id = id;
        this.name = name;
        this.prn = prn;
    }

    //copy constructor
    Student (Student obj2) {
        this.id = obj2.id;
        this.name = obj2.name;
        this.prn = obj2.prn;

    }
    void display() {
        //u know the syntax
    }
}
public class constructors {
    public static void main(String[] args) {
        System.err.println("First obj");
        Student s1 = new Student(1, "John", 1234567890L);
        System.out.println("--");

        //invoking the copy contructor
        Student obj2 = new Student(s1);
        //further u can put the parameters and check the things going 
    }
}

// Private contructors
// this are the contructors that cannot be accessed outside the class
// We can access the private class data by creating the object inside the that private class and then by the static method call and use the return method for the same.
class Student {

    private Student(){ 
        System.out.println("privatre constructor syntax");
    }
    //static method
    public static void  displayMessage(){

        System.out.println("Hello form Raghav");
    }
}
public class constructors {
    public static void main(String[] args) {
    }
}

//contructors overloading 
//we can access the contructors overloading by creating the every object single time for that particular thing.
class Students {
    String name;
    int id;
    long prn;
    Students(String name){
        this.name = name;
        System.out.println("COntructors with one or maore arguments" + name);
    }
    Students(String name, int id) {
        this.id = id;
        System.out.println("with 2 parameters the same constructors" + id);
    }
    Students(long prn){
        this.prn = prn;
        System.out.println("prn" + prn);
    }
    
}
public class constructors {
    public static void main(String[] args) {
    Students s1 = new Students("Raghav");
    Students s2 = new Students("21653");
    Students s3 = new Students("261134521591");
    }
}