package Cryptography;
import java.util.Scanner;
import java.util.Arrays;
import java.io.File;

public class BlockCy {
   
int[] key = {1,4,3,2};
public static void main (String[] args) {
System.out.println("Enter your plaintext message to encrypt");
Scanner input = new Scanner(System.in);
String start = input.nextLine();
char[] orig = new char[start.length()];

for(int i=0; i<start.length(); i++) {
//char[] orig = new char[start.length()];
orig[i] = start.charAt(i); 
}//assigned user input to an array



if (start.length()%4 == 0) {
//when it is a multiple of four
char[] four = new char[start.length()];
for (int f=0; f<(start.length()/4); f++) {
    four[((f*4))] = orig[(f*4)];
    four[((f*4)+2)] = orig[(f*4)+2];
    four[((f*4)+1)] = orig[((f*4)+3)];
    four[((f*4)+3)] = orig[((f*4)+1)];
//System.out.print(Arrays.toString(four));
}
System.out.println(Arrays.toString(four)); //works well enough
}



else {
//when it is not a perfect multiple of four
//ask what to do at edge cases?????????????
// use ~ for padding and shift normally
char[] fourex = new char[start.length() + (4-(start.length()%4))];
for (int i = 4-(start.length()%4) ; i>0; i--) {
    fourex[fourex.length-i] = '~';
} //fill in with tildas
//System.out.println(Arrays.toString(fourex)); //TESTING
//four ex is the original
for (int i=0; i<start.length(); i++) {
fourex[i] = start.charAt(i);
} //filling remainder in
char[] newly = new char[fourex.length];
//ONCE FILLED
for(int f = 0; f< fourex.length/4; f++)  {
 newly[((f*4))] = fourex[(f*4)];
    newly[((f*4)+2)] = fourex[(f*4)+2];
    newly[((f*4)+1)] = fourex[((f*4)+3)];
    newly[((f*4)+3)] = fourex[((f*4)+1)];
}
System.out.println(Arrays.toString(newly));

}
//do most else same
//DONE START HERE

//DO DECRYPTION HERE
System.out.println("Enter an encrypted message to convert it to plantext");
String encry = input.nextLine();
char[] inc = new char[encry.length()];
for(int i = 0; i<encry.length(); i++) {
inc[i] = encry.charAt(i);
} //assigned to array orig inc
char[] plain = new char[inc.length];
for(int f = 0; f< inc.length/4; f++)  {
 plain[((f*4))] = inc[(f*4)];
    plain[((f*4)+2)] = inc[(f*4)+2];
    plain[((f*4)+3)] = inc[((f*4)+1)];
    plain[((f*4)+1)] = inc[((f*4)+3)];
}
System.out.println(Arrays.toString(plain));

//next: read the files and decrypt
File file1 = new File("archive.enc");
File file2 = new File("instructions.enc");
Scanner scan = new Scanner("archive.enc");

}
}



