import java.util.Objects;

public class override1 {

    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Harshal");
        Employee e2 = new Employee(1, "Harshal");

        System.out.println("e1.equals(e2): " + e1.equals(e2)); // true
        System.out.println("e1.hashCode(): " + e1.hashCode());
        System.out.println("e2.hashCode(): " + e2.hashCode());
    }

    static class Employee {
        int id;
        String name;

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Employee)) return false;
            Employee e = (Employee) o;
            return id == e.id && name.equals(e.name);
        }
    }
}
