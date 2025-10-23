package TP1;

import java.util.Scanner;

public class pair_imp {
    public static void main(String args[]){
        Scanner c=new Scanner(System.in);
        System.out.println("Entrer un nombre: ");
        int n=c.nextInt();
        if(n==0){
            System.out.println("Ni pair ni impair.");
        }else if(n%2==0){
            System.out.println("Le nombre est pair.");
        }else{
            System.out.println("Le nombre est impair.");
        }
        c.close();
    }
}
