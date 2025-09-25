import java.io.*;
import java.util.*;

/**
 * Single-file Java project for the three parts of the assignment.
 * - Part a: Sum of Integers Using Autoboxing and Unboxing
 * - Part b: Serialization and Deserialization of a Student Object
 * - Part c: Menu-Based Employee Management System Using File Handling
 * 
 * Compile and run: javac Assignment.java && java Assignment
 */
class Person implements Serializable {  // Made Serializable for Part b and c
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    private static final long serialVersionUID = 1L;
    private String studentId;
    private String[] enrolledCourses;

    public Student(String name, int age, String studentId, String[] enrolledCourses) {
        super(name, age);
        this.studentId = studentId;
        this.enrolledCourses = enrolledCourses;
    }

    public String getStudentId() {
        return studentId;
    }

    public String[] getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student ID: " + studentId);
        System.out.print("Enrolled Courses: ");
        for (String course : enrolledCourses) {
            System.out.print(course + " ");
        }
        System.out.println();
    }
}

class Employee extends Person {
    private static final long serialVersionUID = 1L;
    private String employeeId;
    private double salary;
    private String department;

    public Employee(String name, int age, String employeeId, double salary, String department) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee ID: " + employeeId + ", Salary: $" + salary + ", Department: " + department);
    }

    // For menu display
    @Override
    public String toString() {
        return "Employee{" + "name='" + getName() + "', age=" + getAge() + ", id='" + employeeId + "', salary=" + salary + ", dept='" + department + "'}";
    }
}

public class Assignment {
    public static void main(String[] args) {
        System.out.println("=== Part a: Sum of Integers Using Autoboxing and Unboxing ===");
        partA();

        System.out.println("\n=== Part b: Serialization and Deserialization of a Student Object ===");
        partB();

        System.out.println("\n=== Part c: Menu-Based Employee Management System Using File Handling ===");
        partC();
    }

    // Part a: Sum of Integers Using Autoboxing and Unboxing
    public static void partA() {
        // Create a list of Integer objects (wrappers) - autoboxing happens when adding primitives
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);  // Autoboxing: int 10 -> Integer
        numbers.add(20);  // Autoboxing: int 20 -> Integer
        numbers.add(30);  // Autoboxing: int 30 -> Integer

        int sum = 0;
        for (Integer num : numbers) {
            sum += num.intValue();  // Unboxing: Integer -> int
        }

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum using autoboxing/unboxing: " + sum);  // Output: 60
    }

    // Part b: Serialization and Deserialization of a Student Object
    public static void partB() {
        String filename = "student.ser";

        // Create a Student object
        String[] courses = {"Math 101", "Physics 201"};
        Student originalStudent = new Student("Alice Johnson", 20, "STU123", courses);

        // Serialize the object to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(originalStudent);
            System.out.println("Student object serialized to " + filename);
        } catch (IOException e) {
            System.err.println("Serialization error: " + e.getMessage());
        }

        // Deserialize the object from file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Student deserializedStudent = (Student) ois.readObject();
            System.out.println("Student object deserialized from " + filename);
            deserializedStudent.displayInfo();
            // Output:
            // Name: Alice Johnson, Age: 20
            // Student ID: STU123
            // Enrolled Courses: Math 101 Physics 201 
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization error: " + e.getMessage());
        }

        // Clean up file (optional)
        new File(filename).delete();
    }

    // Part c: Menu-Based Employee Management System Using File Handling
    public static void partC() {
        String filename = "employees.dat";
        List<Employee> employees = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Save Employees to File");
            System.out.println("4. Load Employees from File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addEmployee(scanner, employees);
                    break;
                case 2:
                    displayEmployees(employees);
                    break;
                case 3:
                    saveEmployees(employees, filename);
                    break;
                case 4:
                    loadEmployees(employees, filename);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void addEmployee(Scanner scanner, List<Employee> employees) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();  // Consume newline
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();  // Consume newline
        System.out.print("Enter department: ");
        String dept = scanner.nextLine();

        Employee emp = new Employee(name, age, id, salary, dept);
        employees.add(emp);
        System.out.println("Employee added successfully!");
    }

    private static void displayEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        System.out.println("\n--- All Employees ---");
        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println();
        }
    }

    private static void saveEmployees(List<Employee> employees, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeInt(employees.size());  // Write size first
            for (Employee emp : employees) {
                oos.writeObject(emp);
            }
            System.out.println("Employees saved to " + filename);
        } catch (IOException e) {
            System.err.println("Save error: " + e.getMessage());
        }
    }

    private static void loadEmployees(List<Employee> employees, String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("No file found! Create employees first.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            int size = ois.readInt();
            employees.clear();
            for (int i = 0; i < size; i++) {
                employees.add((Employee) ois.readObject());
            }
            System.out.println("Employees loaded from " + filename + " (" + size + " employees)");
            displayEmployees(employees);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Load error: " + e.getMessage());
        }
    }
}
