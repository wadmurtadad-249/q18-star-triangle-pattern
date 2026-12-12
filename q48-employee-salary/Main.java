public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setSalary(1200.0);
        emp.setSalary(-300.0);

        System.out.println("Employee salary: " + emp.getSalary());
    }
}
