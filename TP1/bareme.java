package TP1;

import java.util.Scanner;

public class bareme {
    public static void main(String args[]){
        Scanner A=new Scanner(System.in);
        float note ;
        do{
            System.out.println("Entrer votre note: ");
            note=A.nextFloat();
        }while(note <0 || note >20);

        if (note < 5 ) {
            System.out.println("D");
        }
        else if (note < 10) {
            System.out.println("C");
        }
        else if (note < 15) {
            System.out.println("B");
        }
        else{
            System.out.println("A");
        }
        A.close();
    }
}
