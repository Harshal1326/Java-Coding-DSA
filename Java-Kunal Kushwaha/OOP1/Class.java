package OOP1;

public class Class {
    public static void main(String[] args) {
        Student kunal = new Student();

        kunal.rno = 13;
        kunal.name = "Harshal";
        kunal.marks = 89.67f;

        System.out.println(kunal.rno);
        System.out.println(kunal.marks);
        System.out.println(kunal.name);
        }
    }
    class Student{
            int rno;
            String name;
            float marks;
}
