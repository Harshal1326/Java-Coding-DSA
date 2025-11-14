package FunctionAndMethods;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun("Haarshal", "Shinde", 78, 57, 90);
    }
    static void fun(String a, String b,int ...v){
        System.out.println( a +" " + b +" " + Arrays.toString(v));
    }
}
