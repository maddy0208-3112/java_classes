// to print the pattern
// 1 
// 3 2 
// 6 5 4 
// 10 9 8 7 
// 15 14 13 12 11 


import java.util.Scanner;

public class Pattern2{
    public static void main(String[] args){
        System.out.print("enter the no. of rows: ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();              // input from the user 
        int num = 1;           // starting of the everything that is 1     
        int start=0;   // starting number of each row 
        for (int i = 1 ; i<=n ; i++){   // i== row number 

            start= num+i-1;            // start number is 1st num + row number -1
            num=num+i;
            for(int j = 1 ; j<=i ; j++){

                System.out.print(start-- +" ");

            }
            System.out.println();
        }
    }
}