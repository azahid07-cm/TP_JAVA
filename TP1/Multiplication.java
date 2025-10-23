package TP1;

import java.util.Scanner;

public class Multiplication {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Entrer un nombre: ");
        int a=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(a+" * "+ i +" = "+a*i);
        }
        sc.close();
    }
}
