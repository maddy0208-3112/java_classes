import java.util.Scanner;

public class Char_Int{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter the character: ");

        char ch = input.next()charAt(0);
        
        System.out.println(ch-'0');

    }
}