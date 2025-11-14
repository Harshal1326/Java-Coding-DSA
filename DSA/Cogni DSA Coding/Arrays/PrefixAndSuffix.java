public class PrefixAndSuffix {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};

        // Prefix sum
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            prefix[i] = prefix[i - 1] + arr[i];
        }
        System.out.println("Prefix Sum: ");
        for(int x : prefix) System.out.print(x + " ");
        System.out.println();


        // Suffix Sum
        int[] suffix = new int[arr.length];
        suffix[arr.length - 1] = arr[arr.length - 1];
        for(int i = arr.length - 2; i >= 0; i--){
            suffix[i] = suffix[i + 1] + arr[i];
        }
        System.out.println("Suffix Sum: ");
        for(int x : suffix) System.out.print(x + " ");
    }
}
