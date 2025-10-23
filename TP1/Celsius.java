package TP1;
import java.util.Scanner;

public class Celsius {
    public static void main(String args[]){
        Scanner b=new Scanner(System.in);
        System.out.print("Entrer une valeur en C: ");
        double C=b.nextDouble();
        double F =C*9/5+32;
        System.out.println("Conversion en Fahrenhet: "+ F);
        b.close();
    }
}
