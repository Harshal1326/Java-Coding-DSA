package LinearSearch;

public class LinearSearch {
    public static void main(String[] args) {
        int[] num = {23, 45, 1, 2, 8, 19, -16, -11, 18};
        int target = 19;

        int ans = LinearSearchs(num, target);
        System.out.println(ans);
    }

    static int LinearSearchs(int[] num, int target){
        if(num.length == 0){
            return -1;
        }
        for(int index = 0; index < num.length; index++){
            int element = num[index];
            if(element == target){
                return index;
            }
        }
        return -1;
    }
}
