class InvalidSalaryException extends Exception {

    public InvalidSalaryException(String message) {
        super(message);
    }
}

class Employee {

    private double salary;

    public Employee(double salary) {
        this.salary = salary;
    }

    public void setSalary(double salary) throws InvalidSalaryException {

        if (salary < 10000) {
            throw new InvalidSalaryException("Salary cannot be less than Rs.10000.");
        }

        this.salary = salary;
        System.out.println("Salary Updated Successfully.");
    }

    public void displaySalary() {
        System.out.println("Current Salary = Rs." + salary);
    }
}

public class JavaApplication12 {

    public static void main(String[] args) {

        Employee emp = new Employee(20000);

        try {

            emp.displaySalary();

            emp.setSalary(25000);

            emp.setSalary(8000);

        }

        catch (InvalidSalaryException e) {

            System.out.println("Salary Error: " + e.getMessage());

        }

        emp.displaySalary();

    }
}