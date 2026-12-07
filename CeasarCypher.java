package Cryptography;
import java.util.Scanner;

public class CeasarCypher {
//public String input;
//Scanner collect = new Scanner(System.in);
public static void main (String[] args) {
    Scanner collect = new Scanner(System.in);
    System.out.println("input your cyphered thing");
    String input = collect.next();


    String[] lalpha = new String[26]; //array of length 26?
    String[] ualpha = new String[26];
    int[] shifts = new int[26];


    char[] ininput = new char[input.length()]; //DO NOT ALTER THIS, this will be the orgiginal!!!
    char[] changeArr = ininput;
    //assign input stuff??

 
   for (int f = 0; f<input.length(); f++) {
   // ininput[f] = (char) input.substring(f, f+1);
   ininput[f] = input.charAt(f);
//ASSIGN TO ARRAY
    //System.out.print(ininput[f]); // for testing, printing entire array
   }

   System.out.println("Your encrypted message was: " + input);
   
   for (int i = 0; i<input.length(); i++) {
        if (65<= ininput[i]);
   }





//test
}
}
