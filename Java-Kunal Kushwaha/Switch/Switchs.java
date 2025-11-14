import java.util.Scanner;

public class Switchs{
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
        int empID = sc.nextInt();
        String empName = sc.next();

        switch(empID){
            case 1:
            System.out.println("Harshal");
            break;

            case 2:
            System.out.println("Kunal Kushwaha");
            break;

            case 3:
            System.out.println("Employee no. 3");
            switch(empName){
                case "IT":
                System.out.println("IT Department");
                break;

                case "Management":
                System.out.println("Management");
                break;

                default:
                System.out.println("N/A");
            }
            break;
        }
    }
}