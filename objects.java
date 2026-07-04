import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;


public class objects {
    static void main() {
        //string methods
//        String s = "Hello Java";
//
//        System.out.println(s.length());
//        System.out.println(s.charAt(2));
//        System.out.println(s.equals("Hello Java"));
//        System.out.println(s.trim());
//        System.out.println(s.toUpperCase());
//        System.out.println(s.substring(1,6));
//        System.out.println(s.contains("Java"));
        HashMap<String, Integer> marks = new HashMap<>();
        Scanner sc = new Scanner(System.in);


        marks.put("Maths", 85);
        marks.put("Physics", 90);
        int a = sc.nextInt();
        System.out.println("Enter ur value here" + a);




    }
}
