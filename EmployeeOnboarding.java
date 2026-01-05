import java.util.Scanner;
public class EmployeeOnboarding {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
    System.out.print("Enter Employee Name:");
    String employeeName = sc.nextLine();
    System.out.print("Enter Employee ID:");
    int employeeID = sc.nextInt();
    System.out.print("Enter Age:");
    int Age = sc.nextInt();
    System.out.print("Enter Salary:");
    double salary = sc.nextDouble();
    System.out.print("Is permanent Employee (true/false):");
    boolean ispermanent = sc.nextBoolean();
    System.out.println("Employee Details");
    System.out.println("employeeName:"+ employeeName);
    System.out.println("employeeID:"+ employeeID);
    System.out.println("Age:"+ Age);
    System.out.println("salary:"+ salary);
    System.out.println("permanent Employee:"+ ispermanent);
    sc.close();
    }
}