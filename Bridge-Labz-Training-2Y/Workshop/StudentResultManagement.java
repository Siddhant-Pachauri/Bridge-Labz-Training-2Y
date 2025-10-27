public class StudentResultManagement {
    public static void main(String[] args) throws NullPointerException, InvalidMarksException, InvalidAgeException {
        String name = "Siddhant";
        int age = 17;
        int[] marks = {85, 90, 95};

        try {
            if (name == null) throw new NullPointerException("Name cannot be null");
            if (age < 18) throw new InvalidAgeException("Age must be 18 or above");
            for (int m : marks)
                if (m < 0 || m > 100) throw new InvalidMarksException("Invalid marks");

            double avg = marks.length == 0 ? 0 : (marks[0] + marks[1] + marks[2]) / 3.0;
            System.out.println("Name: " + name + "\nAge: " + age + "\nAverage: " + avg);

            System.out.println(marks[3]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds");
        } finally {
            System.out.println("Result processing completed");
        }
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) { super(msg); }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) { super(msg); }
}

