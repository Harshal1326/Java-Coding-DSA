package NumberManipulation;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int n = 153;
        System.out.println(n);
        System.out.println(isArmstrong(n));
    }

    static boolean isArmstrong(int n){
        int orignal = n;
        int sum = 0;
        int digits = String.valueOf(n).length();

        while(n > 0){
            int d = n % 10;
            sum += Math.pow(d, digits);
            n /= 10;
        }
        return sum == orignal;
    }
}
