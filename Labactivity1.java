/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labactivity1;

import java.util.Scanner;

/**
 *
 * @author NAVAREZ_CPE113
 */
public class Labactivity1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //create three points
        EngineeringPoint pointA = new EngineeringPoint(3, 4);
        EngineeringPoint pointB = new EngineeringPoint(9, 12);
        EngineeringPoint pointC = new EngineeringPoint(5, 2);

        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");

        // now display the first two terms
        System.out.println("\nPoint A: (" + pointA.getX() + ", " + pointA.getY() + ")");
        System.out.println("Point B: (" + pointB.getX() + ", " + pointB.getY() + ")");

        //calculate the distance and slope between A and B
        double distance = pointA.calculatedistance(pointB);
        double slope = pointA.calculatedistance(pointB);

        System.out.println("\nDistance: " + distance + " units");

        //check if the slope is undefined
        if (Double.isNaN(slope)) {
            System.out.println("Slope: Undefined");
        } else {
            System.out.println("Slope: " + slope);
        }

        //display the second pair of points
        System.out.println("\n===== SECOND PAIR =====");

        System.out.println("Point A: (" + pointA.getX() + ", " + pointA.getY() + ")");
        System.out.println("Point C: (" + pointC.getX() + ", " + pointC.getY() + ")");

        distance = pointA.calculatedistance(pointC);
        slope = pointA.calculatedistance(pointC);

        System.out.println("\nDistance: " + distance + " units");

        if (Double.isNaN(slope)) {
            System.out.println("Slope: Undefined");
        } else {
            System.out.println("Slope: " + slope);
        }
    }
}
