
public class EmployeeSalary
{
    int basicSalary = 30000; // instance variable

    void calculateSalary()
    {
        int bonus = 5000; // local variable
        int totalSalary = basicSalary + bonus;

        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }

    public static void main(String[] args)
    {
        EmployeeSalary employee = new EmployeeSalary();

        employee.calculateSalary();
    }
}