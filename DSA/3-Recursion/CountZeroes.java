public class CountZeroes {
    public static void main(String[] args) {
        int n = 12000002;
        System.out.println(countZeroes(n));
    }
    static int countZeroes(int n){
        if(n == 0) return 0;
        return(n % 10 == 0 ? 1:0) + countZeroes(n / 10);
    }
}
