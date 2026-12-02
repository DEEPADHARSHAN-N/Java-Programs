class Employee {

    // 3 Data Members
    private int empId = 11;
    String empName = "DEEPADHARSHAN";
    public double salary = 70000.50;

    // 3 Methods
    private void displayId() {
        System.out.println("Employee ID: " + empId);
    }

    void displayName() {
        System.out.println("Employee Name: " + empName);
    }

    public void displaySalary() {
        System.out.println("Employee Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee obj = new Employee();

        obj.displayId();
        obj.displayName();
        obj.displaySalary();
    }
}