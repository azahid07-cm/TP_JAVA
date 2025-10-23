package TP1;

import java.util.Scanner;

public class Test_primalite {
    public static void main(String args[]){
        Scanner c=new Scanner(System.in);
        System.out.println("Entrer un nombre: ");
        int n=c.nextInt();
        boolean estP= true;
        if (n<=1) {
            estP=false;
        }else{
            int i=2; 
            while(i<Math.sqrt(n)){
                if (n%i==0) {
                    estP=false;
                    break;
                }else{
                    i++;
                }
            }
        }
        if(estP){
            System.out.printf("%d est premier",n);
        }else{
            System.out.printf("%d est non premier",n);
        }
        c.close();
    }
}
