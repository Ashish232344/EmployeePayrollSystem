public class Payroll {

    private double hra;
    private double da;
    private double grossSalary;

    public void calculateSalary(Employee emp) {

        hra = emp.getBasicSalary() * 0.20;
        da = emp.getBasicSalary() * 0.10;

        grossSalary = emp.getBasicSalary() + hra + da;
    }

    public double getHra() {
        return hra;
    }

    public double getDa() {
        return da;
    }

    public double getGrossSalary() {
        return grossSalary;
    }
}