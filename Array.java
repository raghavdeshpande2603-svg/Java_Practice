public class Array {
    public static void main(String[] args) {
        //basically this is the example of the array code we are printing and array is basically the constainer that stores the value of user input in its container that is user defined and we can just accesss it by using the basic syntax of arry in the main method.
        String[] arr = {"Bannana", "Apple", "Grapes", "Mango", "orange"};
        System.out.println(arr[0]); //this will basically print the value that is user defined in the array container arr and this would be the syntax for accesing the array in java. This was the basic array code just for syntax.
        //also for printing the length of the array we can use the following syntax as follows.
        System.out.println(arr.length); //this will print the length of the array that is basically the number of elements that are present in the array container arr.
        arr[0] = "Pineapple"; //this is the syntax for changing the value of the array container arr and this will change the value of the first element of the array container arr to Pineapple.
        System.out.println(arr[0]);

    }
}
//this loop is will print the whatever the userdefined vaules in the container arr of array and this is the inly startegic way to do so.
public class Array {
    public static void main(String[] args){
        String[] arr = {"Bannana", "Apple", "Grapes", "Mango", "orange"};
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}

//Array of object in Java :
class Student {
    String name;
    int age;
    double rollNo;
}
import java.util.Scanner;
public class Array {
    public static void main(String[] args){
        Student[] arr;
        arr = new Student[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++){
            arr[i]= new Student();
            System.out.println("Enter the name of student " + (i+1) + " : ");
            arr[i].name = sc.nextLine();
            System.out.println("Enter the age of the student " + (i+1) + " : ");
            arr[i].age = sc.nextInt();
            System.out.println("Enter the roll number of the student " + (i+1) + " :");
            arr[i].rollNo = sc.nextDouble();
            sc.nextLine();
        }
        





    }
}