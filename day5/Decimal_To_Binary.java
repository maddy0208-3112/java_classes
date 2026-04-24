import java.util.Scanner;

public class Decimal_To_Binary{
    
    public static void main(String[] args){

        Scanner inp = new Scanner(System.in);

        System.out.print("enter the decimal : ");

        int decimal = inp.nextInt();

        String binary = "";

        while(decimal!=0){

            binary=(decimal%2)+binary;
            decimal=decimal/2;
        }

        System.out.println(binary);

    }
}




