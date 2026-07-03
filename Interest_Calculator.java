public class Interest_Calculator {
    public static void main(String[] args) {
        //We have the Rate and the principal value so we are just gonna clasulate the intreset and the principal
        double Interest;
        double principal;
        double rate;

        principal = 1700;
        rate = 0.25;

        Interest = principal*rate;
        principal = principal + Interest;

        System.out.println(Interest);
        System.out.println(principal);
    }

}