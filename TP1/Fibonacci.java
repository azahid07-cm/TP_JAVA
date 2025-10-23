package TP1;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Entrer un nombre: ");
        int k=sc.nextInt();
        for(int i=1;i<=k;i++){
            System.out.println(i);
        }
        sc.close();
    }
}
