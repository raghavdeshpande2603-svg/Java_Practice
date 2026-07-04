import java.util.Scanner;
public class if_else {
    static void main() {
        System.out.println("Taking the user input and checking whether the user is adult or not based on the input age");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age : ");
        int a = sc.nextInt();
        if (a>=18) {
            System.out.println("You are an adult");
        }
        else {
            System.out.println("You are not an adult");
        }



        System.out.println("Finding whether the number input taken by the user is odd or even");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int a = sc.nextInt();
        if (a % 2 == 0) {
            System.out.println("even");
        }
        else {
            System.out.println("odd");
        }

        //elseif statements

        System.out.println("Checking two numbers are greater or equal to each other");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your 1st number here: ");
        int a = sc.nextInt();
        System.out.println("Enter your 2nd number here: ");
        int b = sc.nextInt();

        if (a==b){
            System.out.println("Equal");
        }
        else if (a>b) {
            System.out.println("The number is smaller than 1st");
        }
        else if (a<b) {
            System.out.println("The number is greater than 1st");
        }
        else {

        }
    }
}
