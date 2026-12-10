package application;

import entities.Rectangle;

import java.util.Scanner;

public class Program {

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Rectangle rectangle = new Rectangle();

        System.out.println("Enter rectangle width and height: ");
        rectangle.width = scanner.nextDouble();
        rectangle.heigth = scanner.nextDouble();

        double area = rectangle.areaRectangle();
        System.out.println("Area: " + area);

        double perimeter = rectangle.perimeterRectangle();
        System.out.println("Perimeter: " + perimeter);

        double diagonal = rectangle.diagonal();
        System.out.println("Diagonal: " + diagonal);

        scanner.close();
    }
}

