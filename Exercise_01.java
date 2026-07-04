//Percentage Calculator
import java.util.Scanner;
public class Exercise_01 {

    static void main() {
        System.out.println("Calculation of marks percentage");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks for English : ");
        float e = sc.nextFloat();
        System.out.println("Enter the marks for Hindi : ");
        float h = sc.nextFloat();
        System.out.println("Enter the marks for Maths : ");
        float m = sc.nextFloat();
        System.out.println("Enter the marks for Science : ");
        float s = sc.nextFloat();

        float Percentage = (e + h + m + s)/400 * 100;
        System.out.println("The total of your marks is : " + Percentage);


    }
}
