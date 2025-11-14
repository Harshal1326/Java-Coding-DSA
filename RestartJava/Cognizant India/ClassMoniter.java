// Q1) https://prepinsta.com/deloitte/coding-questions-and-answers/

import java.util.Scanner;

public class ClassMoniter {
    public static void main(String[] args) {
        int n, p;
        int ans = 0;
        int m = Integer.MAX_VALUE;

        Scanner sc = new Scanner(System.in);
        System.out.print("Number of Students rank: ");
        n = sc.nextInt();

        for(int i = 0; i < n; i++){
            p = sc.nextInt();
            if(p < m){
                m = p;
                ans++;
            }
        }
        System.out.print(ans - 1);
        sc.close();
    }
}