package entities;

public class Rectangle {

    public double width;
    public double heigth;

    public double areaRectangle() {
        return width * heigth;
    }

    public double perimeterRectangle() {
        return (2 * width) + (2 * heigth);
    }

    public double diagonal() {
        return Math.sqrt(width * width + heigth * heigth);
    }

}
