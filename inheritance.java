
import java.util.Scanner;

class Employee {

    long id;
    String name;

    public Employee(long id, String name) {
        this.id = id;
        this.name = name;
    }

    Scanner sc = new Scanner(System.in);

    void display() {
        System.out.println("id");
        id = sc.nextLong();
        System.out.println("name");
        name = sc.next();
    }

}

class developer extends Employee {

    String language;
    int level;

    public developer(long id, String name, String language, int level) {
        super(id, name);
        this.language = language;
        this.level = level;
    }

    void display() {
        super.display(); //extended class
        System.out.println("Language experties");
        language = sc.next();
        System.out.println("Level of the employee");
        level = sc.nextInt();
        System.out.println("ID = " + id);
        System.out.println("name = " + name);
        System.out.println("language = " + language);
        System.out.println("level = " + level);

    }

}

public class inheritance {

    public static void main(String[] args) {

        developer obj2 = new developer(0, "", "", 0);
        obj2.display();

    }
}
