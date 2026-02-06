// Evan Tuck
// Week 3 Assignment 2
// 1/27/26

public class Triangle extends GeometricObject { //Set triangle as subclass of GeometricObject
    double side1 = 1.0; // Data field for side1 with default value
    double side2 = 1.0; 
    double side3 = 1.0; 

    public Triangle() { 
    } 

    public Triangle(double side1, double side2, double side3) { 
        this.side1 = side1; // Assign parameter side1 to class field side1
        this.side2 = side2; 
        this.side3 = side3; 
    } 

    public double getSide1() { return side1; } // Accessor method for side1
    public double getSide2() { return side2; } 
    public double getSide3() { return side3; }

    public double getPerimeter() { // Method to calculate perimeter
        return side1 + side2 + side3; // Return the sum of all three sides
    } 

    public double getArea() { // Method to calculate area
        double s = (side1 + side2 + side3) / 2; 
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3)); 
    } 

    public String toString() { // Method to return string description
        return "Triangle: side1 = " + side1 + " side2 = " + side2 + " side3 = " + side3; 
    } 
} 