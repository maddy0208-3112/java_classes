import java.util.Scanner;

public class Lcm{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        System.out.print("enter A : ");
        int a = input.nextInt();
        
        System.out.print("enter B : ");
        int b = input.nextInt();
        
        int max=(a>b)?a:b;
        
        while(true){
            if (max%a==0 && max%b==0){
                System.out.println("the LCM of " + a+ " , "+ b +" is " + max);
                break;
            }
            max++;
        }
        
    }
}