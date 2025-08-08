class Employee {
    private String empName;
    private String empId;
    private double empSalary;
    private String empDepartment;

    // Constructor
    public Employee(String empName, String empId, double empSalary, String empDepartment) {
        this.empName = empName;
        this.empId = empId;
        this.empSalary = empSalary;
        this.empDepartment = empDepartment;
    }

    // Method to assign a new department
    public void assignDepartment(String newDepartment) {
        this.empDepartment = newDepartment;
        System.out.println(empName + " has been transferred to " + empDepartment + " department.");
    }

    // Method to calculate salary with overtime if applicable
    public double calculateEmpSalary(int hoursWorked) {
        double totalSalary = empSalary;
        if (hoursWorked > 50) {
            int overtime = hoursWorked - 50;
            double overtimeAmount = overtime * (empSalary / 50);
            totalSalary += overtimeAmount;
        }
        return totalSalary;
    }

    // Method to print employee details
    public void printEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Salary: $" + empSalary);
        System.out.println("Department: " + empDepartment);
    }

    public static void main(String[] args) {
        // Creating employee objects with sample data
        Employee[] employees = {
                new Employee("ADAMS", "E7876", 50000, "ACCOUNTING"),
                new Employee("JONES", "E7499", 45000, "RESEARCH"),
                new Employee("MARTIN", "E7900", 50000, "SALES"),
                new Employee("SMITH", "E7698", 55000, "OPERATIONS")
        };

        // Testing the class methods
        for (Employee emp : employees) {
            emp.printEmployeeDetails();
            System.out.println("Updated Salary after 55 hours: $" + emp.calculateEmpSalary(55));
            emp.assignDepartment("HR"); // Changing department to HR
            System.out.println("---------------------------");
 }
}
}
