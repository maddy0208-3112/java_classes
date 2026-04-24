import java.util.Scanner;

public class No_Of_Digits{
    public static void main(String[] args){
        System.out.print("enter the number : ");

        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int count = 0;
        
        while(num!=0){
            num=num/10;
            count+=1;
        }
        System.out.println(count);        
    }
}