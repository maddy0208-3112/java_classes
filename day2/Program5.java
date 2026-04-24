// switch weeks of the day 


import java.util.Scanner;

public class Program5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.print("Enter the day number: ");
        int day  = input.nextInt();

        switch(day){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("monday");
                break;
            case 3:
                System.out.println("tuesday");
                break;
            case 4:
                System.out.println("wednesday");
                break;
            case 5:
                System.out.println("thursday");
                break;
            case 6:
                System.out.println("friday");
                break;
            case 7:
                System.out.println("saturday");
                break;
            default:
                System.out.println("please enter a correct number dumbass (1-7)");
                break;

        }

    
        

    }
}