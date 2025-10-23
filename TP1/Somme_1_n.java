package TP1;

import java.util.Scanner;

public class Somme_1_n {
    public static void main(String args[]){
        Scanner c=new Scanner(System.in);
        System.out.println("Entrer un nombre: ");
        double n=c.nextDouble();
        //la boucle for:

        // double S=0;
        // for(int i=0;i<=n;i++){
        //     S+=i;
        // }

        //la boucle while
        int i=0;
        double S=0;
        while (i<=n) {
            S+=i;
            i++;
        }
        
        System.out.printf("la somme est : %.2f",S);
        c.close();
    }
}
