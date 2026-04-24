// to print the pattern 

// 1 
// 2 3 
// 4 5 6 
// 7 8 9 10 
// 11 12 13 14 15 



import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("enter the no. of rows: ");
        int n = input.nextInt();
        int num = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ +" ");
            }
            System.out.println();
        }

        input.close();
    }
}

    digit=num%10

    

}