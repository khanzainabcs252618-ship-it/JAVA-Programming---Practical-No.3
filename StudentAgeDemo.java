// Custom Exception
class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

// Student Class
class Student {

    public void checkAge(int age) throws InvalidAgeException {

        if (age < 5) {
            throw new InvalidAgeException("Age should not be less than 5.");
        }

        else if (age > 25) {
            throw new InvalidAgeException("Age should not be greater than 25.");
        }

        else {
            System.out.println("Student Age is Valid.");
        }
    }
}

// Main Class
public class StudentAgeDemo {

    public static void main(String[] args) {

        Student s = new Student();

        try {
            s.checkAge(18);
        }
        catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        try {
            s.checkAge(3);
        }
        catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        try {
            s.checkAge(30);
        }
        catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}