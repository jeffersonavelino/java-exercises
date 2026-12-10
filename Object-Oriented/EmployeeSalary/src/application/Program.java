package application;

import entities.Employee;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        Employee employee = new Employee();

        System.out.println("=== EMPLOYEE SALARY ===");
        System.out.println();

        System.out.println("Enter the employee's name: ");
        employee.name = scanner.nextLine();

        System.out.println("Enter gross salary: ");
        employee.grossSalary = scanner.nextDouble();

        System.out.println("Tax: ");
        employee.tax = scanner.nextDouble();

        System.out.println();
        System.out.println("Which percentage to increase salary? ");
        double percentage = scanner.nextDouble();
        employee.increaseSalary(percentage);

        System.out.println("Employee: " + employee);

        scanner.close();
    }
}
