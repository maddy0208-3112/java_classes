// gratest of 3 number if else if


import java.util.Scanner;

public class Program2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.println("Enter the 1st Number");
        int num1 = sc.nextInt();
        System.out.println("Enter the 2nd Number");
        int num2 = sc.nextInt();
        System.out.println("Enter the 3nd Number");
        int num3 = sc.nextInt();

        if (num1>num2 && num1>num3){
            System.out.println(num1+"num1 is largest");
        }
        else if(num2>num1 && num2>num3){
            System.out.println(num2+"num2 is largest");
        }
        else{System.out.println(num3+"num3 is largest");}
        

    }
}