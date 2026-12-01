package Cryptography;
import java.util.Scanner;

public class CeasarCypher {
//public String input;
//Scanner collect = new Scanner(System.in);
public static void main (String[] args) {
    Scanner collect = new Scanner(System.in);
    System.out.println("input your cyphered thing");
    String input = collect.next();


    String[] alpha = new String[26]; //array of length 26?

    String[] ininput = new String[input.length()];
    //assign input stuff??
        int i=0;

 
   for (int f = 0; f<=input.length(); f++) {
    ininput[f] = input.substring(f, f+1);
    System.out.print(ininput[f]);
   }
//test
}
}
