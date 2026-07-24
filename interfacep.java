//an interface is the blueprint of the methods that we talk about in class it is just as defined methods does not tell the method how to work just like the contratc.
interface Animal{
    void sound();
    void eat();
}
class dog implements Animal {
    public void sound() {
        System.out.println("barks");
    }
    public void eat(){
        System.out.println("pedegree");
    }
}
class cat implements Animal {
    public void sound(){
        System.out.println("meowss");
    }
    public void eat(){
        System.out.println("cat food");
    }
}
public class interfacep {
    public static void main(String[] args) {
        dog d = new dog();
        cat c = new cat();
        d.sound();
        d.eat();
        c.sound();
        c.eat();

    }
}