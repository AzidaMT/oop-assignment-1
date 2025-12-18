package oop;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String employeeName = scanner.nextLine();

        System.out.print("Enter employee age: ");
        int employeeAge = scanner.nextInt();

        System.out.print("Is employee male (true/false): ");
        boolean employeeIsMale = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter employee work place: ");
        String workPlace = scanner.nextLine();
        System.out.print("Enter employee experience (years): ");
        float experience = scanner.nextFloat();
        scanner.nextLine();

        Employee employee = new Employee(employeeName, employeeAge, employeeIsMale, workPlace, experience);
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter student age: ");
        int studentAge = scanner.nextInt();

        System.out.print("Is student male (true/false): ");
        boolean studentIsMale = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter student program: ");
        String program = scanner.nextLine();

        System.out.print("Enter completed credits: ");
        float credits = scanner.nextFloat();

        Student student = new Student(studentName, studentAge, studentIsMale, program, credits);
        employee.setSalary(employee.getSalary() + 1);
        student.setCreditsCompleted(student.getCreditsCompleted() + 5);

        System.out.println("\n Employee Info");
        employee.introduce();
        System.out.println("Role: " + employee.getRole());
        System.out.println("Company: " + Employee.companyName);
        System.out.println("Work place: " + employee.getPosition());
        System.out.println("Experience: " + employee.getSalary() + " years");

        System.out.println("\n Student Info");
        student.introduce();
        System.out.println("Role: " + student.getRole());
        System.out.println("Program: " + student.getProgram());
        System.out.println("Completed credits: " + student.getCreditsCompleted());

        scanner.close();
    }
}
