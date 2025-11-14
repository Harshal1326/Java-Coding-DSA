package FunctionAndMethods;

import java.util.Scanner;

public class functions {
    public static void main(String[] args) {
        sum();
    }

    static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the Number 2: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.print("Sum of Numbers is: "+ sum);
    }
}
