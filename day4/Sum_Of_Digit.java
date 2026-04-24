import java.util.Scanner;

public class Sum_Of_Digit{
    public static void main(String[] args){
        System.out.print("enter the number : ");

        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int count = 0;
        
        while(num!=0){
            count+=num%10;
            num=num/10;
        }
        System.out.println(count);        
    }
}