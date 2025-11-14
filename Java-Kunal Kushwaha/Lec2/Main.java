package Lec2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b = sc.nextInt();
        System.out.print("Enter the value of c: ");
        int c = sc.nextInt();

        if(a > b && a > c){
            System.out.println("A is Largest Number");
        }else if(b > a && b > c){
            System.out.println("B is largest Number");
        }else{
            System.out.println("C is Largest Number");
        }
    }
}
