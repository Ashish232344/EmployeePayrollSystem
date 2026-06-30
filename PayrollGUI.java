import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class PayrollGUI extends JFrame {

    JTextField txtEmpId;
    JTextField txtEmpName;
    JTextField txtSalary;

    JButton btnCalculate;
    JButton btnSave;
    JButton btnClear;
    JButton btnExit;

    JPanel headerPanel;
    JPanel leftPanel;
    JPanel rightPanel;

    JLabel msg;

    Font titleFont = new Font("Segoe UI", Font.BOLD, 30);
    Font headingFont = new Font("Segoe UI", Font.BOLD, 18);
    Font normalFont = new Font("Segoe UI", Font.PLAIN, 15);

    public PayrollGUI() {

        setTitle("Employee Payroll Management System");
        setSize(1100,700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createHeader();
        createEmployeePanel();
        createPreviewPanel();

        btnCalculate.addActionListener(e -> calculateSalary());
        btnSave.addActionListener(e -> saveEmployee());
        btnClear.addActionListener(e -> clearFields());

        btnExit.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to Exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION);

            if(choice==JOptionPane.YES_OPTION){
                System.exit(0);
            }

        });

        setVisible(true);

    }

    private void createHeader(){

        headerPanel=new JPanel();
        headerPanel.setLayout(null);
        headerPanel.setBounds(0,0,1100,120);
        headerPanel.setBackground(new Color(50,60,180));

        JLabel icon=new JLabel("👤");
        icon.setFont(new Font("Segoe UI Emoji",Font.PLAIN,60));
        icon.setBounds(80,20,80,80);

        JLabel title=new JLabel("EMPLOYEE PAYROLL MANAGEMENT SYSTEM");
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        title.setBounds(220,20,700,40);

        JLabel sub=new JLabel("Java Swing  •  JDBC  •  MySQL");
        sub.setForeground(Color.WHITE);
        sub.setFont(new Font("Segoe UI",Font.PLAIN,18));
        sub.setBounds(220,65,400,30);

        headerPanel.add(icon);
        headerPanel.add(title);
        headerPanel.add(sub);

        add(headerPanel);

    }

    private void createEmployeePanel(){

        leftPanel=new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(30,150,480,420);
        leftPanel.setBackground(new Color(250,250,255));

        leftPanel.setBorder(new TitledBorder(
                new LineBorder(new Color(40,120,255),2),
                "EMPLOYEE DETAILS",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                headingFont,
                new Color(40,120,255)));

        JLabel lblId=new JLabel("Employee ID");
        lblId.setFont(normalFont);
        lblId.setBounds(30,40,150,25);

        txtEmpId=new JTextField();
        txtEmpId.setBounds(30,70,400,35);
        txtEmpId.setFont(normalFont);

        JLabel lblName=new JLabel("Employee Name");
        lblName.setFont(normalFont);
        lblName.setBounds(30,125,180,25);

        txtEmpName=new JTextField();
        txtEmpName.setBounds(30,155,400,35);
        txtEmpName.setFont(normalFont);

        JLabel lblSalary=new JLabel("Basic Salary");
        lblSalary.setFont(normalFont);
        lblSalary.setBounds(30,210,180,25);

        txtSalary=new JTextField();
        txtSalary.setBounds(30,240,400,35);
        txtSalary.setFont(normalFont);

        btnSave=new JButton("💾 Save");
        btnSave.setBounds(20,315,105,40);
        btnSave.setBackground(new Color(40,167,69));
        btnSave.setForeground(Color.WHITE);

        btnCalculate=new JButton("🧮 Calculate");
        btnCalculate.setBounds(135,315,125,40);
        btnCalculate.setBackground(new Color(0,123,255));
        btnCalculate.setForeground(Color.WHITE);

        btnClear=new JButton("🗑 Clear");
        btnClear.setBounds(270,315,95,40);
        btnClear.setBackground(new Color(255,193,7));

        btnExit=new JButton("Exit");
        btnExit.setBounds(375,315,80,40);
        btnExit.setBackground(new Color(220,53,69));
        btnExit.setForeground(Color.WHITE);

        leftPanel.add(lblId);
        leftPanel.add(txtEmpId);

        leftPanel.add(lblName);
        leftPanel.add(txtEmpName);

        leftPanel.add(lblSalary);
        leftPanel.add(txtSalary);

        leftPanel.add(btnSave);
        leftPanel.add(btnCalculate);
        leftPanel.add(btnClear);
        leftPanel.add(btnExit);

        add(leftPanel);

    }

    private void createPreviewPanel(){

        rightPanel=new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(560,150,500,420);
        rightPanel.setBackground(new Color(245,255,250));

        rightPanel.setBorder(new TitledBorder(
                new LineBorder(new Color(40,180,70),2),
                "PAYSLIP PREVIEW",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                headingFont,
                new Color(40,180,70)));

        msg=new JLabel(
                "<html><center><br><br>"
                +"Payslip Preview will appear here."
                +"<br><br>"
                +"Click Calculate Salary."
                +"</center></html>");

        msg.setBounds(40,80,400,250);
        msg.setHorizontalAlignment(SwingConstants.CENTER);
        msg.setFont(new Font("Segoe UI",Font.PLAIN,18));

        rightPanel.add(msg);

        add(rightPanel);

    }
    // ===========================
    // Calculate Salary
    // ===========================

    private void calculateSalary() {

        try {

            int id = Integer.parseInt(txtEmpId.getText());
            String name = txtEmpName.getText();
            double salary = Double.parseDouble(txtSalary.getText());

            Employee emp = new Employee(id, name, salary);

            Payroll pay = new Payroll();
            pay.calculateSalary(emp);

            msg.setText(
                    "<html><center>"
                    + "<h2>EMPLOYEE PAYSLIP</h2><br>"
                    + "<b>Employee ID :</b> " + emp.getEmpId() + "<br><br>"
                    + "<b>Name :</b> " + emp.getEmpName() + "<br><br>"
                    + "<b>Basic Salary :</b> ₹ " + emp.getBasicSalary() + "<br><br>"
                    + "<b>HRA (20%) :</b> ₹ " + pay.getHra() + "<br><br>"
                    + "<b>DA (10%) :</b> ₹ " + pay.getDa() + "<br><br>"
                    + "<hr>"
                    + "<h2>Gross Salary : ₹ " + pay.getGrossSalary() + "</h2>"
                    + "</center></html>");

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Details!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        }

    }


    // ===========================
    // Save Employee
    // ===========================

    private void saveEmployee(){

        try{

            int id = Integer.parseInt(txtEmpId.getText());
            String name = txtEmpName.getText();
            double salary = Double.parseDouble(txtSalary.getText());

            Employee emp = new Employee(id,name,salary);

            Payroll pay = new Payroll();
            pay.calculateSalary(emp);

            Database db = new Database();
            db.saveEmployee(emp,pay);

            JOptionPane.showMessageDialog(
                    this,
                    "Employee Saved Successfully!\n\nData Stored in MySQL Database.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);

        }

    }


    // ===========================
    // Clear Fields
    // ===========================

    private void clearFields(){

        txtEmpId.setText("");
        txtEmpName.setText("");
        txtSalary.setText("");

        msg.setText(
                "<html><center><br><br>"
                +"Payslip Preview will appear here."
                +"<br><br>"
                +"Click Calculate Salary."
                +"</center></html>");

        txtEmpId.requestFocus();

    }


    // ===========================
    // Main Method
    // ===========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PayrollGUI();

        });

    }

}





