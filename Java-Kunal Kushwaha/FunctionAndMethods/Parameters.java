package FunctionAndMethods;

import java.util.Scanner;

public class Parameters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
         System.out.print("Enter the value of b: ");
        int b = sc.nextInt();

        int ans = sum(a, b);
        System.out.println(ans);  
    }
    static int sum(int a, int b){
        int sum = a + b;
        return sum;
    }
}
