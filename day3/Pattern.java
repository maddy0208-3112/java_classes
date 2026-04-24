// to print this pattern


//       *
//      ***
//     *****
//    *******
//   *********
//  ***********
// *************

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        int row = inp.nextInt();

        int inital = 1 ;

        for (int i = 1 ; i<=row ; i++){ // for each row 

            for (int j = 1 ; j<= row - i ; j++){  // prints the spaces in a row 

                System.out.print(" ");
            }

            for (int j=1 ; j <= 2*i-1 ; j++){
                System.out.print("*");
            }
            
            System.out.println();


        }
    }
}