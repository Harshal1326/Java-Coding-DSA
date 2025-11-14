// import java.util.Scanner;

public class Sample{
    public static void main(String[] args) {
        // System.out.println("Hello World");

        // int a = 10;
        // System.out.println(a);

        // Scanner input = new Scanner(System.in);

        // System.out.print("Enter the Name: ");
        // String name = input.nextLine();
        // System.out.println(name);

        // // Type Casting
        // int num = (int)(67.87);
        // System.out.println(num);

        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 5000;
        float f = 5.67f;
        double d = 0.1234;

        double result = (f*b) + (i/c) - (d*s);
        System.out.println((f*b) +" "+ (i/c) +" " +(d*s));
        System.out.println(result);
    }
}