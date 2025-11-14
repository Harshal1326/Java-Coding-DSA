// Q1) https://prepinsta.com/deloitte/coding-questions-and-answers/


import java.util.Scanner;

public class CoronaOfComputers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        for(int i : arr){
            System.out.print(i >> k);
            System.out.print(" ");
        }
        sc.close();
    }
}
