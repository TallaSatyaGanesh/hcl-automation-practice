abstract class Employee 
{
    private int empId;
    private String name;
    public Employee(int empId, String name) 
    {
        this.empId = empId;
        this.name = name;
    }
    public int getEmpId() 
    {
        return empId;
    }
    public void setEmpId(int empId) 
    {
        this.empId = empId;
    }
    public String getName() 
    {
        return name;
    }
    public void setName(String name) 
    {
        this.name = name;
    }
    public abstract double calculateSalary();
    public void displayDetails() {
        System.out.println("Employee ID : " + getEmpId());
        System.out.println("Name        : " + getName());
        System.out.println("Total Salary: " + calculateSalary());
        
    }
}
class FullTimeEmployee extends Employee 
{
    private double monthlySalary;
    public FullTimeEmployee(int empId, String name, double monthlySalary) 
    {
        super(empId, name);
        this.monthlySalary = monthlySalary;
    }
    public double getMonthlySalary() 
    {
        return monthlySalary;
    }
    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int empId, String name, int hoursWorked, double hourlyRate) 
    {
        super(empId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public int getHoursWorked() 
    {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) 
    {
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() 
    {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) 
    {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() 
    {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeePayrollApp 
{
    public static void main(String[] args) 
    {
        Employee emp1 = new FullTimeEmployee(101, "Ganesh", 55000.00);
        Employee emp2 = new PartTimeEmployee(102, "Ishan", 80, 450.00);

        emp1.setName("Ganesh");

        System.out.println("=== Employee Salary Details ===");
        emp1.displayDetails();
        emp2.displayDetails();
    }
}