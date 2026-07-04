import java.util.Scanner;
public class loops_questions {
    static void main() {
        System.out.println("Printing the sum of n natural numbers based on user input");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number here : ");
        int a = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < a; i++) {
            sum = sum + i;
            System.out.println(sum);
        }
    }
}
