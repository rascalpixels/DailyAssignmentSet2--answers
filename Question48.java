public class Question48 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setSalary(-1000);
        emp.setSalary(4500.00);

        System.out.printf("Employee Salary: %.2f%n", emp.getSalary());
    }
}
