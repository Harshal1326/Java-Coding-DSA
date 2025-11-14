import java.util.Scanner;

public class Arrays{
    public static void main(String[] main){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];
        for(int i = 0; i < arr1.length; i++){
            arr1[i] = i;
        }

        for(int i = 0; i < arr1.length; i++){
            System.out.println(arr1[i]);
        }
    }
}