package OOP1;

public class ConstructorOverloading {
    public static void main(String[] args) {
        Student1 harshal = new Student1();
        System.out.println(harshal.rno);

        Student1 kunal = new Student1(15, "kunal", 90.78f);
        System.out.println(kunal.rno);
        System.out.println(kunal.name);
        System.out.println(kunal.marks);
    }
}

class Student1 {
    int rno;
    String name;
    float marks;

    // Default constructor
    Student1() {
        this.rno = 13;
        this.name = "Harshal";
        this.marks = 89.67f;
    }

    // Parameterized constructor
    Student1(int rollno, String name, float marks) {
        this.rno = rollno;
        this.name = name;
        this.marks = marks;
    }
}
