package TP1;

import java.util.Scanner;

public class Factorielle {
    public static void main(String args[]){
        Scanner n=new Scanner(System.in);
        long number;
        do{
            System.out.println("Saisir un nombre positif:");
            number=n.nextLong();
        }while(number<0);
        int f=1;
        for(int i=1;i<=number;i++){
            f*=i;
        }
        System.out.println(number+"!= "+f);
        n.close();
    }
}
