import java.util.ArrayList;
import java.util.List;

public class RearrangeElements {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, -5, 6, -7, 8, 9};
    }

    static void rearrangeAlternate(int[] arr){
        int n = arr.length;
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(arr[i] >= 0){
                pos.add(arr[i]);
            }else{
                neg.add(arr[i]);
            }
        }

        // Merge back altering
        int i = 0, p = 0, ng = 0;
        boolean turnPositive = true; // start with positive

        while(p < pos.size() && ng < neg.size()){
            
        }
    }
}
