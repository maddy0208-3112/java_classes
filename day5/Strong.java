import java.util.Scanner;

public class Armstrong{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.print("enter the strong number: ");

        int num= inp.nextInt();
        int dup = num ;
        int sum = 0;
        int fact = 1 ;

        while (dup!=0){
            int digit = dup%10;
            for (int i=digit ; i>=2 ;i--){
                fact*=i;
            }
            sum+=fact;
            fact = 1;
            dup/=10;
        }
        System.out.println((sum==num)?"yes it is a strong number":"no its not a strong number");
    }
        
}