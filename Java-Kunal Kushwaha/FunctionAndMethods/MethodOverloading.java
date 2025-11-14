package FunctionAndMethods;

public class MethodOverloading {
    public static void main(String[] args) {
        System.out.println(fun(67, 89));
        System.out.println(fun(78, 78, 78));

    }
    static int fun(int a, int b){
        return a + b;
    }

    // static int fun(int a, int b){
    //     return a + b;
    // }

    static int fun(int a, int b, int c){
        return a + b + c;
    }


}
