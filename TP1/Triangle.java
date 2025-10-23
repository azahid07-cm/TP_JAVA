package TP1;

import java.util.Scanner;

public class Triangle {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("donner la valeur de a: ");
        float a=sc.nextFloat();
        System.out.print("donner la valeur de b: ");
        float b=sc.nextFloat();
        System.out.print("donner la valeur de c: ");
        float c=sc.nextFloat();
        if(a+b>c && b+c>a && a+c>b){
            System.out.println("Ce triangle est valide.");
            if(a==b && a==c){
                System.out.println("Triangle équilatéral.");
            }else if(a==b || a==c || b==c){
                System.out.println("Triangle isocèle.");
            }else{
                System.out.println("Triangle scalène.");
            }
        }else{
            System.out.println("Ce triangle est no valide!");
        }
        sc.close();
    }
}
