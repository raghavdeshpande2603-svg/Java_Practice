import java.util.Scanner;
public class Switch {
    static void main() {
        System.out.println("Taking user input to show there birth month with the help of switch");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of your birth month : ");
        int button = sc.nextInt();

        switch (button) {
            case 1 :
                System.out.println("jan");
                break;
            case 2 :
                System.out.println("feb");
                break;
            case 3 :
                System.out.println("march");
                break;
            case 4 :
                System.out.println("april");
                break;
            case 5 :
                System.out.println("may");
                break;
            case 6 :
                System.out.println("june");
                break;
            case 7 :
                System.out.println("july");
                break;
            case 8 :
                System.out.println("august");
                break;
            case 9 :
                System.out.println("sept");
                break;
            case 10 :
                System.out.println("oct");
                break;
            case 11 :
                System.out.println("nov");
                break;
            case 12:
                System.out.println("dec");
                break;

            default:
                System.out.println("Invalid number");
        }

    }
}
