package TP1;

import java.util.Scanner;

public class bissextile {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Entrer une annee: ");
        int ann=sc.nextInt();
        if((ann%4==0 && ann%100!=0) || (ann%400==0)){
            System.out.printf("%d est bissextile.",ann);
        }else{
            System.out.printf("%d est non bissextile.",ann);
        }
        sc.close();
    }
}
