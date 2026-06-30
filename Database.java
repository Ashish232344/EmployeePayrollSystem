import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Database {

    Connection con;

    public Database() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/payroll",
            "root",
            "ashish@12345");

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void saveEmployee(Employee emp, Payroll pay) {

        try {

            String sql = "INSERT INTO employee VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getEmpName());
            ps.setDouble(3, emp.getBasicSalary());
            ps.setDouble(4, pay.getHra());
            ps.setDouble(5, pay.getDa());
            ps.setDouble(6, pay.getGrossSalary());

            ps.executeUpdate();

            System.out.println("Employee Saved Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}