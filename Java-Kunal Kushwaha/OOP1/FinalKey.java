package OOP1;

public class FinalKey {
    public static void main(String[] args) {
        final A kunal = new A("Kunal");
        kunal.name = "Harshal";

        System.out.println(kunal.name);
        // kunal = new A("NEw Object"); // will give error as its final keyword
    
    }
}

class A{
    final int num = 10;
    String name;

    public A(String name){
        this.name = name;
    }
}
