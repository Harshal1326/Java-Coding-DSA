import java.util.Scanner;

public class Enhanced{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empID = sc.nextInt();
        String Department = sc.next();

        switch(empID){
            case 1:
            System.out.println("Harshal");
            break;

            case 2:
            System.out.println("Kunal Kushwaha");
            break;

            case 3:
            System.out.println("Employee No 3");
            switch(Department){
                case "IT":
                System.out.println("IT Department");
                break;

                case "Management":
                System.out.println("Management Department");
                break;

                default:
                System.out.println("Invalid Department");
            }
            break;

            default:
            System.out.println("Invalid Employee ID");
        }

    }
}