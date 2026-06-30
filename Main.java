import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     EMPLOYEE PAYROLL SYSTEM");
        System.out.println("====================================");

        System.out.print("Enter Employee ID: ");
        int id = input.nextInt();

        input.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = input.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = input.nextDouble();

        // Constructor
        Employee emp = new Employee(id, name, salary);

        Payroll pay = new Payroll();
        pay.calculateSalary(emp);

        System.out.println("\n====================================");
        System.out.println("         EMPLOYEE PAYSLIP");
        System.out.println("====================================");
        System.out.println("Employee ID      : " + emp.getEmpId());
        System.out.println("Employee Name    : " + emp.getEmpName());
        System.out.printf("Basic Salary     : %.2f\n", emp.getBasicSalary());
        System.out.printf("HRA (20%%)        : %.2f\n", pay.getHra());
        System.out.printf("DA (10%%)         : %.2f\n", pay.getDa());
        System.out.println("------------------------------------");
        System.out.printf("Gross Salary     : %.2f\n", pay.getGrossSalary());
        System.out.println("====================================");
        System.out.println("      THANK YOU");
        System.out.println("====================================");

        Database db = new Database();
        db.saveEmployee(emp, pay);
        input.close();
        
    }
}