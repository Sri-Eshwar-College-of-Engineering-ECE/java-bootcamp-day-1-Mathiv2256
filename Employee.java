
public class Employee {

    int basicSalary = 70000;

    public void calculateSalary() {
        int bonus = 6000;
        int Total = basicSalary + bonus;

        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("Bonus : " + bonus);
        System.out.println("Total Salary : " + Total);
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.calculateSalary();
    }
}