package Cryptography;
import java.util.Scanner;
import java.util.Arrays;

public class BlockCy {
   
int[] key = {1,4,3,2};
public static void main (String[] args) {
System.out.println("Enter your plaintext message to decrypt");
Scanner input = new Scanner(System.in);
String start = input.nextLine();
char[] orig = new char[start.length()];

for(int i=0; i<start.length(); i++) {
//char[] orig = new char[start.length()];
orig[i] = start.charAt(i); 
}//assigned user input to an array

if (start.length()%4 == 0) {
//when it is a multiple of four
//CODE HERE
char[] four = new char[start.length()];
for (int f=0; f<(start.length()/4); f++) {
    four[((f*4))] = orig[(f*4)];
    four[((f*4)+2)] = orig[(f*4)+2];
    four[((f*4)+1)] = orig[((f*4)+3)];
    four[((f*4)+3)] = orig[((f*4)+1)];
//System.out.print(Arrays.toString(four));
}
System.out.print(Arrays.toString(four));
}

else {
//when it is not a perfect multiple of four
//ask what to do at edge cases?????????????
// use ~ for padding and shift normally
char[] fourex = new char[start.length() + (4-(start.length()%4))];
}
//do most else same


}
}



