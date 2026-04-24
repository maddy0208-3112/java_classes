import java.util.Scanner;

public class Reverse{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.print("enter the number: ");
        
        int num = inp.nextInt() , int sum = 0;
        while(n!=0){
            int rem = num%10;
            sum=sum*10+rem;
            num=num/10;
        }
        System.out.println("the reverse is "+ sum);
    }
}



