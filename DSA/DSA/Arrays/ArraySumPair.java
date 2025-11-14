~public class ArraySumPair {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 3, 6};
        int target = 9;

        boolean found = false;

        // check all pairs
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    System.out.println("Pair Found (" + arr[i] + "," + arr[j] + ")");
                    found = true;
                }
            }
        }
        if(! found){
            System.out.println("No Pair Found");
        }
    }
}
