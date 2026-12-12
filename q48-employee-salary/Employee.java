public class Employee {
    private double salary;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be a positive value.");
        }
    }

    public double getSalary() {
        return salary;
    }
}
