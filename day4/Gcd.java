import java.util.Scanner;

public class Gcd{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        System.out.print("enter A : ");
        int a = input.nextInt();
        
        System.out.print("enter B : ");
        int b = input.nextInt();
        
        while(b!=0){
            int temp = b;
            b=a%b;
            a=temp;
        }
        System.out.println("GCD is: " + a);
        //System.out.println("lcm is : " + a*b/gcd(a,b));

       
        
    }
}