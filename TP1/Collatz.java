package TP1;

import java.util.Scanner;

public class Collatz {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Entrer un nombre: ");
        int k=sc.nextInt();
        int i=0;
        System.out.print("Suite: "+ k);
        while(k!=1){
            if(k%2==0){
                k/=2;
            }else{
                k=3*k+1;
            }
            i++;
            System.out.print("-> "+ k);
        }
        System.out.println(" Nombre des etapes est: "+i);
        sc.close();
    }
}
