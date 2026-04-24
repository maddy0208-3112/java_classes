// nested if else using hall ticket and attendance percentage 



import java.util.Scanner;

public class Program4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // creating object for scanner -- classname ref.var. = new Scanner(System.in)

        System.out.println("Enter the attendace : ");
        int attendace = sc.nextInt();

        boolean hasHallTicket=true;

        if(hasHallTicket){

            if(attandence>=60){
                System.out.println("yes eligible for the exam");
            }
            else{
                System.out.println("Pay the fine and write the exam");
            }

        }
        else{
            System.out.println("not allowed to the exam ");

        }

    
        

    }
}