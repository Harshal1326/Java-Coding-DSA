package OOP1;

public class Constructor {
    public static void main(String[] args) {
        Student kunal = new Student();
        Const harshal = new Const();

        System.out.println(kunal.rno); //0- defsult value as its not having like class Student here ! 
        System.out.println(harshal.rno);
    }
}

class Const{
    int rno;
    String name;
    float marks;

    Const() {
            this.rno = 13;
            this.name = "Harshal";
            this.marks = 89.67f;
        }
}
