// to print a pattern
// 1
// 0 1
// 1 0 1
// 0 1 0 1
// 1 0 1 0 1

import java.util.Scanner;

public class Pattern3{
    public static void main(String[] args){
        System.out.print("enter the no. of rows: ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        
        int num=1;
        
        for (int i = 1 ; i<=n ; i++){
            
            num=i%2!=0?1:0;

            for(int j = 1 ; j<=i ; j++){
                
                System.out.print(num + " ");
                
                num=(num==1)?0:1;
 
            }
            System.out.println();
        }
    }
}

