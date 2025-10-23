package TP1;
import java.util.Scanner;
import java.lang.Math;

public class Aire_cercle {
    public static void main(String args[]){
        Scanner a =new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double r=a.nextDouble();
        System.out.println("Area: "+ r*r*Math.PI);
        a.close();
    }
}
