import java.util.Scanner;
public class rough {
    static void main() {
        System.out.println("Printing the table of 2 using loop");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int a;
        int sum;
        for (a = 1; a < 11 ; a++) {
            sum = a * i;
            System.out.println(i+" x "+a+" = "+sum);
        }

    }
}
