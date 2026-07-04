public class Methods {
    public void printMessange() {
        //here we have created a void method printMessage that we can call out when needed further in the program this done to keep our program clean and organized.
        System.out.println("Hello world");
    }
    public static void main(String[]args) {
            //the meaining of void here is that it does not return any value
            Methods m = new Methods();
            m.printMessange();
            //here its actually m is the variable where the method is contained just to have the instance of the class and we can call the method from it we can just do it by doing Raghav obj = new Raghav(); and the obj.whatever the method is as follows its just like the protocol for calling it bellow in main  class.

        }
}



///alternate method for the same but this is considered to be the good practice instead also the static method here can be clled without creating the object of that instance 
class Test {
    static void hello(){
        System.out.println("Hello World");
    }
}
public class Methods {
    public static void main(String[] args) {
        Test.hello();
        
        
    }
}
/* here we have just creted a class Test and inside it we have created a static method hello() which is called in the main method of the Practice class. The output of this program will be "Hello World" printed on the console. The use of static here allows us to call the method without creating an instance of the Test class. We have directly called the static method from the class we have creted upwards and also we dont need to have an instance of that class here in the main method as we directly have creted the class specialy for that and this considered to be the goo practice instead*/