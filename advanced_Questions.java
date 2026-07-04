import java.util.Scanner;
public class advanced_Questions {
    static void main() {
        System.out.println("Printing the rectangle made of stars");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n % 2 == 0 && n > 2 && n < 5){
            System.out.println("Not Weird");
        }
        else if (n % 2 == 0 && n > 6 && n < 20) {
            System.out.println("Weird");
        }
        else if (n % 2 == 0 && n > 20) {
            System.out.println("Not Weird");
        }
        else {
            System.out.println("Weird");
        }

    }
}
