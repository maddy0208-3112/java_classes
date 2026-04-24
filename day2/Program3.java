// program to find out the leap year


import java.util.Scanner;

public class Program3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.println("Enter the year");
        int year = sc.nextInt();
        

        if (year % 4==0 && year % 100 !=0 || year %400==0){
            System.out.println(year+" yes it is a leap year");
        }
        else{
            System.out.println(year+" no it isn't a leap year");

        }
        
        

    }
}