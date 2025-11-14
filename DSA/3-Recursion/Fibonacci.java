public class Fibonacci {
    public static void main(String[] args) {
        int n = 7;
        System.out.println(finonacci(n));
    }
    static int finonacci(int n){
        if(n <= 1) return n;
        return finonacci(n- 1) + finonacci(n - 2);
    }
}
