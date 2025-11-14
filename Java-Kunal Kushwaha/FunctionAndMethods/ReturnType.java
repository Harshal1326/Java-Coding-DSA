package FunctionAndMethods;

import java.util.Scanner;

public class ReturnType {
    public static void main(String[] args) {
        int ans = sum();
        System.out.println(ans);
    }

    static int sum(){
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the Number 2: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("Sum of Numbers is: "+ sum);

        return sum();
    }
}
