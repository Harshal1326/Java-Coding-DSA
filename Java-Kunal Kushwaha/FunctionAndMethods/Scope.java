package FunctionAndMethods;

// import java.util.Scanner;

// public class Scope{
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 20;
//         // System.out.println(marks);    // error - outside scope
//     }
//     static void random(int marks){
//         int num = 67;
//         System.out.println(num);
//         System.out.println(marks);
//     }
// }

public class Scope{
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        {
            // int a = 28; // error- its already initialized outisde so 
            a = 30; // no error - its initialied outside but used inside
            b= 50;

            int c = 40;
        }
        // c = 70;     // thaat one initialised inside cannot be used outside
        int c = 60;    // that one initialised inside canbe initialised outside also
        
    }
}