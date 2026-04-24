// greatest of 2 numbers  if eles 

import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.println("Enter the 1st Number");
        int num1 = sc.nextInt();
        System.out.println("Enter the 2nd Number");
        int num2 = sc.nextInt();

        if (num1>num2){
            System.out.println(num1+"num1 is largest");
        }
        else{
            System.out.println(num2+"num2 is largest");
        }
        

    }
}