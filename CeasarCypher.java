package Cryptography;
import java.util.Scanner;
import java.util.Arrays;
//referenced website: https://www.geeksforgeeks.org/java/simplest-method-to-print-array-in-java/
//refernce 2: https://www.geeksforgeeks.org/java/array-copy-in-java/

public class CeasarCypher {
//public String input;
//Scanner collect = new Scanner(System.in);
public static void main (String[] args) {
    Scanner collect = new Scanner(System.in);
    System.out.println("input your cyphered thing");
    String input = collect.nextLine();


    String[] lalpha = new String[26]; //array of length 26?
    String[] ualpha = new String[26];
    int[] shifts = new int[26];


    char[] ininput = new char[input.length()]; //DO NOT ALTER THIS, this will be the orgiginal!!!
  //  char[] changeArr = ininput.clone(); move to when filled
    //assign input stuff??

 
   for (int f = 0; f<input.length(); f++) {
   // ininput[f] = (char) input.substring(f, f+1);
   ininput[f] = input.charAt(f);
//ASSIGN  user input TO ARRAY
    //System.out.print(ininput[f]); // for testing, printing entire array ?
   }
char[] changeArr = ininput.clone();


   System.out.println("Your encrypted message was: " + input);

for ( int shift = 0; shift<26; shift++) { //each possible alpha shift
   
   for (int i = 0; i<input.length(); i++) { //each letter of phrase
        if (97<=ininput[i] && ininput[i] <= 122)
        {
            if ((char)(ininput[i] +shift) > 122) {
           int moverestart =   (ininput[i] + shift) - 122  ;
            changeArr[i] = (char) (96 + moverestart); //so that it restarts in teh lowercase section??????
            }
            else  {
              changeArr[i] = (char) (ininput[i] +shift);
            }
          //  changeArr[i] = (char) (ininput[i] + move); must recast as char bc would auto "upgrade" to int
            //code to shift lowercase
        }
       else if (65<=ininput[i] && ininput[i] <= 90) 
       {
           //code to shift uppercase
           if((char)ininput[i]+shift <= 90) {
           changeArr[i] = (char) (ininput[i] +shift); //what happens to end cases? how to cap and return to the beginning of ascii for either up or low case?
           }
           else{
           int funkyshift =   (ininput[i] + shift) - 90;
               changeArr[i] = (char) (64 + funkyshift);
           }
       }
       //here, the symbols should naturally stay the same? same with any invalid characters and spaces?
   }
           System.out.println("Trial "+ shift + ":" + Arrays.toString(changeArr));
    collect.close();

}
}
}
