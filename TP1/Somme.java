package TP1;
import java.util.Scanner;

public class Somme {
    public static void main(String args[]){
        Scanner sc=new Scanner (System.in);
        System.out.println("Entrer le premier nombre: ");
        int n1=sc.nextInt();
        System.out.println("Entrer le deuxieme nombre: ");
        int n2=sc.nextInt();
        int S=n1+n2;
        System.out.println("La somme des deux nombres est "+ S);
        sc.close();
    }
}
