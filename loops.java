public class loops {
    static void main() {
        System.out.println("Printing the numbers form 0 to 10");
        //here counter is kept so that the loop dosen't become the infinite loop and the memory wont get full due it
        //for (initialization;condition;updation){} ---syntax
        for (int num=0; num<11; num = num + 1) {
            System.out.println(num);
        }
        //using while loop for the same
        int i = 0;
        while(i < 11){
            System.out.println(i);
            i++;
        }
        //using do while loop
//        int i = 0;
//        do {
//            System.out.println(i);
//            i++;
//
//        }
//        while(i < 11);
    }
}
