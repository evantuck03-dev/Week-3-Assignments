// Evan Tuck
// Week 3 Assignment 2
// 1/27/26

import java.util.Scanner; 

public class GeometricObject { // Base class for geometric shapes
    private String color = "white"; // for color
    private boolean filled = false; // Data field for filled status

    public GeometricObject() { 
    } 

    public String getColor() { return color; } 
    public void setColor(String color) { this.color = color; } 

    public boolean isFilled() { return filled; } 
    public void setFilled(boolean filled) { this.filled = filled; } // Mutator method for filled status

    public static void main(String[] args) { //main method for file to run
        Scanner input = new Scanner(System.in); //scanner for keyboard input

        System.out.print("Enter three sides:  "); //asks user for data
        double s1 = input.nextDouble(); //store the sides
        double s2 = input.nextDouble();
        souble s3 = input.nextDouble();

        Triangle triangle = new Trinagle(s1, s2, s3); // create triangle using other class

        System.out.print("Enter the color:  ");
        trianlge.setColor(input.next());

        System.out.print("Enter a boolean value for filled (True/False):  ");
        triangle.setFilled(input.nextBoolean()); //update status

        System.out.println("the ares is  " + triangle.getArea()); //print area etc.
        System.out.println("The perimeter is  " + triangle.getPerimeter());
        System.out.println(triangle.toString()); //print description

    }
} 
