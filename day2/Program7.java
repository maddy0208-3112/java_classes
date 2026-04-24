// finding vowel

import java.util.Scanner;
public class Program7 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.print("Enter the letter: ");
        char ch  = input.next().charAt(0);
        
        if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'|| ch=='E'||ch=='I'||ch=='O'||ch=='U' ){ System.out.println(ch + " : Yup its a VOWEL");}
        else{System.out.println(ch + " : NOPE");}
    }
}