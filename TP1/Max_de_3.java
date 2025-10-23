package TP1;

import java.util.Scanner;

public class Max_de_3 {
    public static void main(String args[]){
        Scanner c=new Scanner(System.in);
        System.out.println("Entrer premier nombre: ");
        double n1=c.nextDouble();
        System.out.println("Entrer deuxieme nombre: ");
        double n2=c.nextDouble();
        System.out.println("Entrer troisieme nombre: ");
        double n3=c.nextDouble();
        if(n1>n2 && n1>n3){
            System.out.printf("%.2f est le plus grand.",n1);
        }else if(n2>n1 && n2 >n3){
            System.out.printf("%.2f est le plus grand.",n2);
        }else{
            System.out.printf("%.2f est le plus grand.",n3);
        }
        c.close();
    }
}
