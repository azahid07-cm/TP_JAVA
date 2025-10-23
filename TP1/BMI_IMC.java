package TP1;
import java.util.Scanner;

public class BMI_IMC {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Entrer la masse:");
        float m=sc.nextFloat();
        System.out.println("Entrer la taille: ");
        float t=sc.nextFloat();
        float IMC=m/(t*t);
        System.out.printf("Votre IMC est: %.2f",IMC);
        sc.close();
    }
}
