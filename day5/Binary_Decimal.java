import java.util.Scanner;

public class Binary_Decimal{

    public static void main(String[] args){
        
        Scanner inp = new Scanner(System.in);

        System.out.print("enter the binary : ");

        String binary = inp.next();

        int power = 0,decimal =0;

        for (int i=binary.length()-1 ; i>=0 ; i--){    // length of -1 

            int val = binary.charAt(i)-'0';
            decimal = decimal+val* (int) Math.pow(2,power++);

        }
        System.out.println(decimal);
    }
}
