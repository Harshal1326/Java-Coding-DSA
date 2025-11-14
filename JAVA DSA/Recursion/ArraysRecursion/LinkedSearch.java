package Recursion.ArraysRecursion;

import java.util.ArrayList;

public class LinkedSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3 ,4, 6 ,7 ,56, 23};
        int[] arr1 = {1, 2, 3 ,4, 7 ,7 ,56, 23};
        System.out.println(find(arr, 6, 0));
        System.out.println(findIndex(arr, 6, 0));

        System.out.println(findAllIndex(arr1, 7, 0));
    }

    static boolean find(int[] arr, int target, int index){
        if(index == arr.length){
            return false;
        }
        return arr[index] == target || find(arr, target, index + 1);
    }

    static int findIndex(int[] arr, int target, int index){
        if(arr[index] == target){
            return index;
        }else{
            return findIndex(arr, target, index + 1);
        }
    }

    static ArrayList<Integer> list = new ArrayList<>();
    static void findAllIndex(int[] arr1, int target, int index){
        if(index == arr1.length){
            return;
        }
        if(arr1[index] == target){
            list.add(index);
        }
        findAllIndex(arr1, target, index + 1);
    }
}
