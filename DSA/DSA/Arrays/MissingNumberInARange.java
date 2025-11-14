public class MissingNumberInARange {
    public static void main(String[] args) {
        int[] arr ={1, 2, 4, 6, 3, 7, 8, 10, 5};
        int start = 1;
        int end = 10;

        for(int i = start; i <= end; i++){
            boolean found = false;

            // Linear Search in an Array
            for(int j = 0; j < arr.length; j++){
                if(arr[j] == i){
                    found = true;
                    break;
                }
            }
            if(! found){
                System.out.println("Missing Number: " + i);
            }
        }
    }
}
