package FunctionAndMethods;

// import JAVA-KUNAL-KUSHWAHA.functions;

import java.util.Scanner;

public class Amstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Ente the value: ");
        int n = in.nextInt();

        System.out.println();

        boolean ans = isAmstrong(n);
        System.out.println(ans);
    }
    static boolean isAmstrong(int n){
        int orignal = n;
        int sum = 0;

        while(n > 0){
            int rem = n % 10;
            n = n / 10;
            sum = sum + rem*rem*rem;
        }
        return  sum == orignal;
    }
}
